package com.micro.main.serviceimpl;

import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.micro.main.common.ExcelUtils;
import com.micro.main.common.PdfUtil;
import com.micro.main.common.Utility;
import com.micro.main.dto.ExperienceLetterDto;
import com.micro.main.dto.GetDocumentsDto;
import com.micro.main.dto.OfferLetterDto;
import com.micro.main.dto.UserDocumentsDto;
import com.micro.main.dto.UserPdfDto;
import com.micro.main.entity.AppEntity;
import com.micro.main.entity.EmpResignationRequest;
import com.micro.main.entity.UserDetailsEntity;
import com.micro.main.entity.UserDocuments;
import com.micro.main.repository.AppRepository;
import com.micro.main.repository.EmpResignationRequestRepository;
import com.micro.main.repository.JoiningDocumentsRepository;
import com.micro.main.repository.UserDetailsRepository;
import com.micro.main.service.JoiningDocumentsService;

import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class JoiningDocumentsServiceImpl implements JoiningDocumentsService {

	@Value("${file.storage.location}")
	private String storageLocation;

	@Value("${file.max.size}")
	private long maxFileSize;

	@Autowired
	JoiningDocumentsRepository jDRepo;

	@Autowired
	AppRepository appRepo;

	@Autowired
	private ResourceLoader resourceLoader;

	@Autowired
	UserDetailsRepository userRepo;

	@Autowired
	EmpResignationRequestRepository resgRepo;

	@Override
	public ResponseEntity<Map<String, Object>> storeFile(MultipartFile file, UserDocumentsDto dto) throws IOException {

		Integer empCode = dto.getEmpCode();
		String documentType = dto.getDocumentType();

		if (file == null || file.isEmpty()) {
			return ResponseEntity.badRequest().body(Utility.fail("File is missing or empty"));
		}

		if (file.getSize() > maxFileSize) {
			return ResponseEntity.badRequest().body(Utility.fail("File size exceeds"));
		}

		Path empFolderPath = Paths.get(storageLocation, Utility.getParsedStringValue(empCode));
		Files.createDirectories(empFolderPath);

		String newFileName = System.currentTimeMillis() + "_" + file.getOriginalFilename(); // avoid overwrites
		Path filePath = empFolderPath.resolve(newFileName);
		file.transferTo(filePath.toFile());

		UserDocuments existingDoc = jDRepo.findByEmpCodeAndDocType(empCode, documentType);

		if (existingDoc != null && existingDoc.getDocumentLocation() != null) {
			Path oldFilePath = Paths.get(existingDoc.getDocumentLocation()).toAbsolutePath();
			if (Files.exists(oldFilePath)) {
				Files.delete(oldFilePath);
			}

			existingDoc.setDocumentLocation(filePath.toString());
			existingDoc.setDocumentName(dto.getDocumentName());
			existingDoc.setDisplayName(dto.getDisplayName());
			existingDoc.setModifiedOn(LocalDate.now());
			existingDoc.setStatus("1");

			jDRepo.save(existingDoc);
			return ResponseEntity.ok(Utility.success(existingDoc, "Document updated successfully"));
		}

		UserDocuments document = new UserDocuments();
		document.setEmpCode(empCode);
		document.setDocumentLocation(filePath.toString());
		document.setDocumentType(documentType);
		document.setDocumentName(dto.getDocumentName());
		document.setDisplayName(dto.getDisplayName());
		document.setCreatedOn(LocalDate.now());
		document.setStatus("1");

		jDRepo.save(document);
		return ResponseEntity.ok(Utility.success(document, "Document uploaded successfully"));
	}

	@Override
	public ResponseEntity<Resource> loadDocument(Integer empCode, String documentType) throws FileNotFoundException {
		UserDocuments document = jDRepo.findByEmpCodeAndDocType(empCode, documentType);

		if (document == null || document.getDocumentLocation() == null) {
			return ResponseEntity.notFound().build();
		}

		Path filePath = Paths.get(document.getDocumentLocation());
		if (!Files.exists(filePath)) {
			return ResponseEntity.notFound().build();
		}

		try {
			// Resource is now loaded via ResourceLoader → easy to mock
			Resource resource = resourceLoader.getResource(filePath.toUri().toString());

			if (!resource.exists() || !resource.isReadable()) {
				throw new FileNotFoundException("File not found or not readable");
			}

			String mimeType;
			try {
				mimeType = Files.probeContentType(filePath);
			} catch (IOException e) {
				mimeType = "application/octet-stream";
			}

			return ResponseEntity.ok().contentType(MediaType.parseMediaType(mimeType))
					.header(HttpHeaders.CONTENT_DISPOSITION,
							"inline; filename=\"" + filePath.getFileName().toString() + "\"")
					.body(resource);

		} catch (Exception e) {
			throw new FileNotFoundException("Invalid file path or resource error: " + filePath.toUri());
		}
	}

	@Override
	public Map<String, Object> deleteDocument(Integer empCode, String documentType) throws FileNotFoundException {
		UserDocuments document = jDRepo.findByEmpCodeAndDocType(empCode, documentType);

		if (document == null || document.getDocumentLocation() == null) {
			throw new FileNotFoundException("Document not found");
		}

		Path filePath = Paths.get(document.getDocumentLocation()).toAbsolutePath();
		try {
			if (Files.exists(filePath)) {
				Files.delete(filePath);
				document.setStatus("2");
				jDRepo.save(document);
				log.info("File deleted successfully.");
				return Utility.success("File deleted successfully.");
			} else {
				log.info("File does not exist, skipping deletion.");
				return Utility.fail("File does not exist, skipping deletion.");
			}

		} catch (IOException e) {
			e.printStackTrace();
			throw new RuntimeException("Failed to delete the file", e);
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> getDocument(Integer empCode) {
		try {
			if (empCode == null) {
				return ResponseEntity.badRequest().body(Utility.fail("data is empty"));
			}

			List<UserDocuments> userList = jDRepo.findByEmpCode(empCode);

			if (userList == null || userList.isEmpty()) {
				log.info("employee not found or no documents found");
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(Utility.fail("No documents found for this employee"));
			}

			// Convert to DTO list
			List<GetDocumentsDto> dtoList = userList.stream().map(doc -> {
				GetDocumentsDto dto = new GetDocumentsDto();
				dto.setEmpCode(doc.getEmpCode());
				dto.setDisplayName(doc.getDisplayName());
				dto.setDocumentName(doc.getDocumentName());
				dto.setDocumentType(doc.getDocumentType());
				dto.setDocumentLocation(doc.getDocumentLocation());
				return dto;
			}).toList(); // .collect(Collectors.toList());

			log.info("user documents data fetched successfully");
			return ResponseEntity.ok(Utility.success(dtoList, "User document list fetched successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("exception while fetching documents: " + e.getMessage()));
		}
	}

	@Override
	public byte[] getExcelData(Object object) {

		List<AppEntity> appList = new ArrayList<>();
		try {
			appList = appRepo.findAllData();
		} catch (Exception e) {
			log.info("Error occured while fetching User List : " + e);
		}
		if (appList.isEmpty()) {
			return new byte[0];
		}

		try (XSSFWorkbook workbook = new XSSFWorkbook()) {
			XSSFSheet sheet = workbook.createSheet("Users");

			CellStyle headerCellStyle = ExcelUtils.getHeaderCellStyleBlue(workbook);
			Row headerRow = sheet.createRow(0);
			String[] userData = ExcelUtils.getUserList();
			for (int i = 0; i < userData.length; i++) {
				Cell createTopHeaderCell = headerRow.createCell(i);
				createTopHeaderCell.setCellValue(userData[i]);
				createTopHeaderCell.setCellStyle(headerCellStyle);
			}

			int rowindex = 1;
			int col = 0;

//			CellStyle cellDateBodyStyle = ExcelUtils.getCellDateBodyStyle(workbook);
			CellStyle cellintBodyStyle = ExcelUtils.getCellNumberBodyStyle(workbook);

			for (AppEntity appData : appList) {
				col = 0;
				XSSFRow createRow = sheet.createRow(rowindex);

				ExcelUtils.createCellValue(createRow, col++, rowindex++, cellintBodyStyle);
				ExcelUtils.createCellValue(createRow, col++, appData.getEmpCode(), cellintBodyStyle);
				ExcelUtils.createCellValue(createRow, col++, appData.getEmpNumber(), cellintBodyStyle);
				ExcelUtils.createCellValue(createRow, col++, appData.getUserName(), cellintBodyStyle);
				ExcelUtils.createCellValue(createRow, col++, appData.getDesignation(), cellintBodyStyle);
				ExcelUtils.createCellValue(createRow, col++, appData.getRole(), cellintBodyStyle);
			}

			ExcelUtils.updatSizeAll(workbook, col);
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			workbook.write(baos);
			baos.close();
			return baos.toByteArray();

		} catch (IOException e) {
			log.info("Error occured in User List Data: " + e);
		}
		return new byte[0];
	}

	@Override
	public byte[] generateResumePdf(Integer empNumber) {

		AppEntity appEntity = appRepo.findByEmpNumber(empNumber);
		if (appEntity == null) {
			throw new RuntimeException("User not found");
		}

		UserDetailsEntity entity = userRepo.findByEmpNumber(empNumber);
		List<UserDocuments> docList = jDRepo.findByEmpCode(appEntity.getEmpCode());

		UserPdfDto dto = new UserPdfDto();

		if (entity.getEmpCode() != null)
			dto.setEmpCode(entity.getEmpCode());
		if (entity.getEmpNumber() != null)
			dto.setEmpNumber(entity.getEmpNumber());
		if (entity.getFirstName() != null)
			dto.setFirstName(entity.getFirstName());
		if (entity.getLastName() != null)
			dto.setLastName(entity.getLastName());
		if (entity.getEmail() != null)
			dto.setEmail(entity.getEmail());
		if (entity.getContactNumber() != null)
			dto.setContactNumber(entity.getContactNumber());
		if (entity.getCity() != null)
			dto.setCity(entity.getCity());
		if (entity.getCountry() != null)
			dto.setCountry(entity.getCountry());
		if (entity.getPincode() != null)
			dto.setPincode(entity.getPincode());
		if (entity.getSkills() != null)
			dto.setSkills(entity.getSkills());
		if (entity.getDisplayName() != null)
			dto.setDisplayName(entity.getDisplayName());
		if (entity.getGender() != null)
			dto.setGender(entity.getGender());
		if (entity.getBloodGroup() != null)
			dto.setBloodGroup(entity.getBloodGroup());
		if (entity.getExperience() != null)
			dto.setExperience(entity.getExperience());
		if (entity.getFatherName() != null)
			dto.setFatherName(entity.getFatherName());
		if (entity.getMotherName() != null)
			dto.setMotherName(entity.getMotherName());
		if (entity.getDateOfBirth() != null)
			dto.setDateOfBirth(entity.getDateOfBirth());
		if (entity.getManagerECode() != null)
			dto.setManagerEmpCode(entity.getManagerECode());
		if (entity.getManagerName() != null)
			dto.setManagerName(entity.getManagerName());
		if (entity.getSalary() != null)
			dto.setProvidedSalary(entity.getSalary());
		if (appEntity.getSalaryExpected() != null)
			dto.setExpectedSalary(appEntity.getSalaryExpected());
		if (appEntity.getDesignation() != null)
			dto.setDesignation(appEntity.getDesignation());
		if (appEntity.getRole() != null)
			dto.setRole(appEntity.getRole());
		if (appEntity.getDoj() != null)
			dto.setDoj(appEntity.getDoj().toLocalDate());

		List<UserPdfDto> docDtoList = (docList != null ? docList.stream()
				.filter(doc -> doc.getDocumentName() != null && doc.getDocumentType() != null).map(doc -> {
					UserPdfDto docDto = new UserPdfDto();
					docDto.setDocName(doc.getDocumentName());
					docDto.setDocType(doc.getDocumentType());
					return docDto;
				}).toList() : new ArrayList<>());

		byte[] profileImage = entity.getProfileImage();

		ByteArrayOutputStream out = new ByteArrayOutputStream();
		PdfUtil.generatePdf(dto, docDtoList, profileImage, out);
		return out.toByteArray();
	}

	@Override
	public byte[] generateOfferLetter(Integer empCode) {

		AppEntity app = appRepo.findByEmpCode(empCode);
		if (app == null) {
			throw new RuntimeException("User not found");
		}

		OfferLetterDto dto = new OfferLetterDto();
		if (app.getUserName() != null)
			dto.setUserFullName(app.getUserName());
		if (app.getSalaryExpected() != null)
			dto.setSalary(app.getSalaryExpected());
		if (app.getDesignation() != null) {
			dto.setDesignation(app.getDesignation());
		}
		if (app.getDoj() != null) {
			dto.setDoj(app.getDoj().toLocalDate());
		}

		ByteArrayOutputStream out = new ByteArrayOutputStream();
		PdfUtil.generateOfferLetter(dto, app, out);
		return out.toByteArray();
	}

	@Override
	public byte[] generateExpLetter(Integer empNumber) {

		AppEntity app = appRepo.findByEmpNumber(empNumber);
		UserDetailsEntity user = userRepo.findByEmpNumber(empNumber);
		String requestStatus = "APPROVED";
		EmpResignationRequest resig = resgRepo.findByEmpNumberAndReqStatus(empNumber, requestStatus);
		if (app == null && user == null && resig == null) {
			throw new RuntimeException("User not found");
		}
	
		ExperienceLetterDto dto = new ExperienceLetterDto();
		if (app.getUserName() != null)
			dto.setUserFullName(app.getUserName());

		if (app.getDesignation() != null) {
			dto.setDesignation(app.getDesignation());
		}
		if (app.getDoj() != null) {
			dto.setDoj(app.getDoj().toLocalDate());
		}
		if (user.getFirstName() != null) {
			dto.setFirstName(user.getFirstName());
		}
		if (user.getLastName() != null) {
			dto.setLastName(user.getLastName());
		}
		if (resig.getLastWorkingDay() != null) {
			dto.setLwd(resig.getLastWorkingDay());
		}
		dto.setEmpNumebr(empNumber);
		dto.setGender(user.getGender());

		ByteArrayOutputStream out = new ByteArrayOutputStream();
		PdfUtil.generateExperienceLetter(dto, app, user, resig, out);
		return out.toByteArray();
	}

}
