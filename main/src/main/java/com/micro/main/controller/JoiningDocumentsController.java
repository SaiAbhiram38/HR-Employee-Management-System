package com.micro.main.controller;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.micro.main.common.Utility;
import com.micro.main.dto.UserDocumentsDto;
import com.micro.main.service.JoiningDocumentsService;

import org.springframework.core.io.Resource;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/app/documents")
@Slf4j
public class JoiningDocumentsController {

	@Autowired
	JoiningDocumentsService jdService;

	@PostMapping("/upload")
	public ResponseEntity<Map<String, Object>> uploadFile(@RequestParam("file") MultipartFile file,
			@RequestParam("request") String requestJson) throws IOException {

		try {
			ObjectMapper objectMapper = new ObjectMapper();
			UserDocumentsDto requestDto = objectMapper.readValue(requestJson, UserDocumentsDto.class);

			ResponseEntity<Map<String, Object>> savedDoc = jdService.storeFile(file, requestDto);
			return ResponseEntity.ok(Utility.success(savedDoc));
		} catch (Exception e) {
			log.info("Error in create user :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to upload"));
		}
	}

	@GetMapping("/download")
	public ResponseEntity<Resource> previewDocument(@RequestParam("empCode") Integer empCode,
			@RequestParam("documentType") String documentType) {
		try {
			return jdService.loadDocument(empCode, documentType);
		} catch (FileNotFoundException e) {
			return ResponseEntity.notFound().build();
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	@PostMapping("/delete")
	public ResponseEntity<Map<String, Object>> deleteDocument(@RequestParam("empCode") Integer empCode,
			@RequestParam("documentType") String documentType) {

		try {
			jdService.deleteDocument(empCode, documentType);
			return ResponseEntity.ok(Utility.success("Document deleted successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Error deleting the document"));
		}
	}

	@GetMapping("/getDocument/{empCode}")
	public ResponseEntity<Map<String, Object>> myRole(@PathVariable Integer empCode) {

		log.info("getDocument api called");
		try {
			return jdService.getDocument(empCode);
		} catch (Exception e) {
			log.info("Error in myRole :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to check myRole exception is: " + e));
		}

	}

	@GetMapping("/getExcelData")
	public ResponseEntity<byte[]> onNotice() {
		try {
			byte[] excelBytes = jdService.getExcelData(null);

			HttpHeaders headers = new HttpHeaders();
			headers.add("Content-Disposition", "attachment; filename=UserDetailsList.xlsx");
			headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);

			return ResponseEntity.ok().headers(headers).body(excelBytes);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(("Error occurred in fetch: " + e).getBytes());
		}
	}

	@GetMapping("/generateResume/{empNumber}")
	public ResponseEntity<byte[]> generateResume(@PathVariable Integer empNumber) {
	    try {
	        // Call the service and get just the byte[] content
	        byte[] pdfBytes = jdService.generateResumePdf(empNumber);

	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_PDF);
	        headers.setContentDisposition(
	            ContentDisposition.attachment()
	                .filename("User_" + empNumber + ".pdf")
	                .build()
	        );

	        return ResponseEntity
	                .ok()
	                .headers(headers)
	                .body(pdfBytes);

	    } catch (Exception e) {
	        return ResponseEntity
	                .status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(("Error occurred while generating PDF: " + e.getMessage()).getBytes());
	    }
	}
	
	@GetMapping("/generateOfferLetter/{empCode}")
	public ResponseEntity<byte[]> generateOfferLetter(@PathVariable Integer empCode) {
	    try {
	        // Call the service and get just the byte[] content
	        byte[] pdfBytes = jdService.generateOfferLetter(empCode);

	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_PDF);
	        headers.setContentDisposition(
	            ContentDisposition.attachment()
	                .filename("OfferLetter_" + empCode + ".pdf")
	                .build()
	        );

	        return ResponseEntity
	                .ok()
	                .headers(headers)
	                .body(pdfBytes);

	    } catch (Exception e) {
	        return ResponseEntity
	                .status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(("Error occurred while generateOfferLetter: " + e.getMessage()).getBytes());
	    }
	}
	
	@GetMapping("/generateExpLetter/{empNumber}")
	public ResponseEntity<byte[]> generateExpLetter(@PathVariable Integer empNumber) {
	    try {
	        // Call the service and get just the byte[] content
	        byte[] pdfBytes = jdService.generateExpLetter(empNumber);

	        HttpHeaders headers = new HttpHeaders();
	        headers.setContentType(MediaType.APPLICATION_PDF);
	        headers.setContentDisposition(
	            ContentDisposition.attachment()
	                .filename("ExperienceLetter_" + empNumber + ".pdf")
	                .build()
	        );

	        return ResponseEntity
	                .ok()
	                .headers(headers)
	                .body(pdfBytes);

	    } catch (Exception e) {
	        return ResponseEntity
	                .status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(("Error occurred while generateExpLetter: " + e.getMessage()).getBytes());
	    }
	}


}
