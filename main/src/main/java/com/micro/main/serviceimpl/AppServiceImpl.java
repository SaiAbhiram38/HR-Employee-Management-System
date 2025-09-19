package com.micro.main.serviceimpl;

import java.awt.image.BufferedImage;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import javax.imageio.ImageIO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.micro.main.common.Utility;
import com.micro.main.dto.AppDto;
import com.micro.main.dto.AssignEmpNumberDto;
import com.micro.main.dto.BirthdayDto;
import com.micro.main.dto.CreateAnnouncementsDto;
import com.micro.main.dto.GetAllAnnouncementsDto;
import com.micro.main.dto.GetAnnouncementsDto;
import com.micro.main.dto.GetMessagesDto;
import com.micro.main.dto.GetUserProfileDto;
import com.micro.main.dto.MyRoleDto;
import com.micro.main.dto.NoEmpNumberCountDto;
import com.micro.main.dto.NoRoleCountDto;
import com.micro.main.dto.NoSalaryCountDto;
import com.micro.main.dto.SendMessageDto;
import com.micro.main.dto.TeamMemberDto;
import com.micro.main.dto.UpdatePasswordDto;
import com.micro.main.dto.UserDetailsDto;
import com.micro.main.dto.UserProfileDto;
import com.micro.main.entity.Announcements;
import com.micro.main.entity.AppEntity;
import com.micro.main.entity.ChatMessages;
import com.micro.main.entity.UserDetailsEntity;
import com.micro.main.jwt.JWTUtil;
import com.micro.main.repository.AnnouncementsRepository;
import com.micro.main.repository.AppRepository;
import com.micro.main.repository.ChatMessagesRepository;
import com.micro.main.repository.UserDetailsRepository;
import com.micro.main.service.AppService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class AppServiceImpl implements AppService {

	@Autowired
	AppRepository appRepo;

	@Autowired
	PasswordEncoder passwordEncoder;

	@Autowired
	UserDetailsRepository userDetRepo;

	@Autowired
	private JWTUtil jwtUtil;

	@Autowired
	private ChatMessagesRepository chatRepo;

	@Autowired
	private AnnouncementsRepository annRepo;

	private static final String NOTFOUND = "No data found";
	private static final String EMPNOTFOUND = "employee not found";

	@Override
	public ResponseEntity<Map<String, Object>> createUser(AppDto data) {

		try {
			if (data == null) {
				return ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}

			Integer empCode = data.getEmpCode();
			String password = data.getPassword();

			if (empCode == null) {
				return ResponseEntity.badRequest().body(Utility.fail("Employee Code is required"));
			}

			if (password == null) {
				return ResponseEntity.badRequest().body(Utility.fail("Password is required"));
			}

			if (!isValidPassword(password)) {
				log.info("Password is weak");
				return ResponseEntity.badRequest().body(Utility.fail("Your Password is weak"));
			}

			AppEntity app = appRepo.findByEmpCode(empCode);

			if (app != null) {
				log.info("User already exist");
				return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(Utility.fail("User already exist"));
			} else {
				app = new AppEntity();
				app.setEmpCode(empCode);
				app.setUserName(data.getUserName());
				app.setEmail(data.getEmail());
				app.setDesignation(data.getDesignation());
				app.setSalaryExpected(data.getSalaryExpected());
				app.setDoj(LocalDateTime.now());
				app.setStatus("1");
				app.setPassword(passwordEncoder.encode(password));
				appRepo.save(app);
				return ResponseEntity.ok().body(Utility.success("Registered successfully"));
			}

		} catch (Exception e) {
			log.error("Exception during registration", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception during registration: " + e.getMessage()));
		}

	}

	private boolean isValidPassword(String password) {
		boolean hasUpperCase = false;
		boolean hasLowerCase = false;
		boolean hasDigit = false;
		boolean hasSpecialChar = false;
		boolean hasLength = password.length() >= 8;
		String specialCharacters = "!@#$%^&*?";

		for (int i = 0; i < password.length(); i++) {
			char ch = password.charAt(i);
			if (ch >= 'A' && ch <= 'Z') {
				hasUpperCase = true;
			} else if (ch >= 'a' && ch <= 'z') {
				hasLowerCase = true;
			} else if (ch >= '0' && ch <= '9') {
				hasDigit = true;
			} else if (specialCharacters.indexOf(ch) != -1) {
				hasSpecialChar = true;
			}
		}

		return hasUpperCase && hasLowerCase && hasDigit && hasSpecialChar && hasLength;
	}

//	@Override
//	public ResponseEntity<Map<String, Object>> loginUser(AppDto data) {
//
//		Map<String, Object> response = new HashMap<>();
//		try {
//			if (data == null) {
//				return ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
//			}
//			AppEntity user = appRepo.findByEmpNumber(data.getEmpNumber());
//			if (user == null) {
//				log.info(EMPNOTFOUND);
//				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Utility.fail(EMPNOTFOUND));
//			}
//			if (user.getRole() == null) {
//
//				log.info("User is restricted to login");
//				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Utility.fail("User is restricted to login"));
//			}
//
//			boolean passwordMatches = passwordEncoder.matches(data.getPassword(), user.getPassword());
//
//			if (!passwordMatches) {
//				log.info("login failed: password mismatch");
//				return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
//						.body(Utility.fail("Login failed: password mismatch"));
//			}
//			log.info("login successfully");
//			response.put("empCode", user.getEmpCode());
//			response.put("empNumber", user.getEmpNumber());
//			response.put("role", user.getRole());
//			response.put("userName", user.getUserName());
//			return ResponseEntity.ok(Utility.success(response, "Login Successfully"));
//
//		} catch (Exception e) {
//
//			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//					.body(Utility.fail("exception while login: " + e));
//		}
//
//	}

	@Override
	public ResponseEntity<Map<String, Object>> loginUser(AppDto data) {

		Map<String, Object> response = new HashMap<>();
		try {
			if (data == null) {
				return ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}

			AppEntity user = appRepo.findByEmpNumber(data.getEmpNumber());
			if (user == null) {
				log.info(EMPNOTFOUND);
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Utility.fail(EMPNOTFOUND));
			}

			if (user.getRole() == null) {
				log.info("User is restricted to login");
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Utility.fail("User is restricted to login"));
			}

			boolean passwordMatches = passwordEncoder.matches(data.getPassword(), user.getPassword());
			if (!passwordMatches) {
				log.info("login failed: password mismatch");
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
						.body(Utility.fail("Login failed: password mismatch"));
			}

			// Generate JWT token
			String jwtToken = jwtUtil.generateToken(user.getEmpNumber().toString());

			// Build response
			response.put("empCode", user.getEmpCode());
			response.put("empNumber", user.getEmpNumber());
			response.put("role", user.getRole());
			response.put("userName", user.getUserName());
			response.put("token", jwtToken);

			log.info("login successfully");
			return ResponseEntity.ok(Utility.success(response, "Login Successfully"));

		} catch (Exception e) {
			log.info("Exception while login: " + e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while login: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> assignRole(AppDto data) {

		try {
			if (data == null) {
				return ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}
			AppEntity user = appRepo.findByEmpNumber(data.getEmpNumber());
			if (user == null) {
				log.info(EMPNOTFOUND);
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(EMPNOTFOUND));
			}

			if (user.getRole() != null && user.getEmpNumber().equals(data.getEmpNumber())
					&& user.getRole().equals(data.getRole())) {

				log.info("employee is already in existing Role");
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(Utility.fail("employee is already in existing Role"));
			}

			user.setRole(data.getRole().toUpperCase());
			appRepo.save(user);
			log.info("role assigned successfully");
			return ResponseEntity.ok(Utility.success("role assigned Successfully"));

		} catch (Exception e) {

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("exception while assigning role: " + e));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> myRole(Integer empNumber) {

		try {
			if (empNumber == null) {
				return ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}
			AppEntity user = appRepo.findByEmpNumber(empNumber);
			if (user == null) {
				log.info(EMPNOTFOUND);
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Utility.fail(EMPNOTFOUND));
			}
			MyRoleDto data = new MyRoleDto();
			data.setEmpCode(user.getEmpCode());
			data.setEmpNumber(empNumber);
			data.setUserName(user.getUserName());
			data.setEmail(user.getEmail());
			data.setDesignation(user.getDesignation());
			data.setRole(user.getRole());
			data.setSalary(user.getSalaryExpected());
			data.setDoj(Utility.getDateFormat4(user.getDoj()));
			log.info("user role data fetched successfully");
			return ResponseEntity.ok(Utility.success(data, "user role data fetched successfully"));

		} catch (Exception e) {

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("exception while getting my role: " + e));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> savePersonalInfo(UserDetailsDto data) {

		try {
			if (data == null) {
				return ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}
			UserDetailsEntity user = userDetRepo.findByEmpCode(data.getEmpCode());
			if (user != null) {
				userDetails(user, data);

				userDetRepo.save(user);
			} else {
				user = new UserDetailsEntity();
				user.setEmpCode(data.getEmpCode());
				user.setEmpNumber(data.getEmpNumber());
				userDetails(user, data);
				user.setGender(data.getGender());
				user.setBloodGroup(data.getBloodGroup());
				user.setFatherName(data.getFatherName());
				user.setMotherName(data.getMotherName());
				user.setStatus("1");
				user.setCreatedOn(LocalDate.now());
				userDetRepo.save(user);
			}
			return ResponseEntity.ok(Utility.success("Personal info saved successfully"));

		} catch (Exception e) {

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("exception while saving personal info exception is: " + e));
		}

	}

	private void userDetails(UserDetailsEntity user, UserDetailsDto data) {

		user.setDisplayName(data.getDisplayName());
		user.setFirstName(data.getFirstName());
		user.setLastName(data.getLastName());
		user.setSkills(data.getSkills());
		user.setCity(data.getCity());
		user.setCountry(data.getCountry());
		user.setPincode(data.getPincode());
		user.setExperience(data.getExperience());
		user.setContactNumber(data.getContactNumber());
		user.setEmail(data.getEmail());
		user.setDateOfBirth(data.getDateOfBirth());

	}

	@Override
	public ResponseEntity<Map<String, Object>> getPersonalInfo(Integer empNumber) {

		try {
			if (empNumber == null) {
				return ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}
			UserDetailsEntity user = userDetRepo.findByEmpNumber(empNumber);
			if (user == null) {
				log.info(EMPNOTFOUND);
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Utility.fail(EMPNOTFOUND));
			}

			UserDetailsDto data = new UserDetailsDto();
			data.setEmpCode(user.getEmpCode());
			data.setEmpNumber(empNumber);
			data.setDisplayName(user.getDisplayName());
			data.setFirstName(user.getFirstName());
			data.setLastName(user.getLastName());
			data.setSkills(user.getSkills());
			data.setCity(user.getCity());
			data.setCountry(user.getCountry());
			data.setPincode(user.getPincode());
			data.setGender(user.getGender());
			data.setBloodGroup(user.getBloodGroup());
			data.setExperience(user.getExperience());
			data.setFatherName(user.getFatherName());
			data.setMotherName(user.getMotherName());
			data.setContactNumber(user.getContactNumber());
			data.setEmail(user.getEmail());
			data.setDateOfBirth(user.getDateOfBirth());
			data.setSalary(user.getSalary());
			data.setManagerEmpCode(user.getManagerECode());
			data.setManagerName(user.getManagerName());
			log.info("user Personal data fetched successfully");
			return ResponseEntity.ok(Utility.success(data, "user personal data fetched successfully"));

		} catch (Exception e) {

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("exception while getting personal info: " + e));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> assignSalary(UserDetailsDto data) {

		try {
			if (data == null) {
				return ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}
			UserDetailsEntity user = userDetRepo.findByEmpNumber(data.getEmpNumber());
			if (user == null) {
				log.info(EMPNOTFOUND);
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(EMPNOTFOUND));
			}

			if (user.getSalary() != null) {
				if (user.getEmpNumber().equals(data.getEmpNumber()) && user.getSalary().equals(data.getSalary())) {

					log.info("employee has already existing salary");
					return ResponseEntity.status(HttpStatus.NOT_FOUND)
							.body(Utility.fail("employee has already existing salary"));
				}
			}

			user.setSalary(data.getSalary());
			userDetRepo.save(user);
			log.info("Salary assigned successfully");
			return ResponseEntity.ok(Utility.success("Salary assigned Successfully"));

		} catch (Exception e) {

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("exception while assigning Salary: " + e));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> getNoRoleCount() {

		try {

			List<AppEntity> appList = appRepo.findNoRoleData();
			if (appList == null) {
				log.info(NOTFOUND);
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}

			List<NoRoleCountDto> dtoList = appList.stream().map(app -> {
				NoRoleCountDto dto = new NoRoleCountDto();
				dto.setEmpCode(app.getEmpCode());
				dto.setEmpNumber(app.getEmpNumber());
				dto.setUserName(app.getUserName());
				dto.setDesignation(app.getDesignation());
				return dto;
			}).toList();
			// .collect(Collectors.toList()); used tolist in the place of commented one
			Map<String, Object> response = Utility.success(dtoList);
			response.put("count", dtoList.size()); // Add count here
			return ResponseEntity.ok(response);

		} catch (Exception e) {

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("exception while getting noRoleCount data: " + e));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> saveProfileImage(UserProfileDto dto) {

		try {
		    UserDetailsEntity info = userDetRepo.findByEmpNumber(dto.getEmpNumber());
		    MultipartFile file = dto.getProfileImage();

		    if (info == null || file == null || file.isEmpty()) {
		        log.info("No data found or file missing");
		        return ResponseEntity.status(HttpStatus.NOT_FOUND)
		                .body(Utility.fail("No data or image file found"));
		    }

		    // Check content type
		    String contentType = file.getContentType();
		    if (!("image/jpeg".equalsIgnoreCase(contentType) || "image/png".equalsIgnoreCase(contentType))) {
		        log.warn("Invalid file type: {}", contentType);
		        return ResponseEntity.badRequest()
		                .body(Utility.fail("Only JPEG or PNG images are allowed"));
		    }

		    // Validate the file really is an image
		    BufferedImage bufferedImage = ImageIO.read(file.getInputStream());
		    if (bufferedImage == null) {
		        log.warn("Invalid image file uploaded");
		        return ResponseEntity.badRequest()
		                .body(Utility.fail("Invalid image file"));
		    }

		    // Save image as byte[]
		    byte[] bytes = file.getBytes();
		    info.setProfileImage(bytes);
		    userDetRepo.save(info);

		    return ResponseEntity.ok(Utility.success("Image Uploaded Successfully"));

		} catch (Exception e) {
		    log.error("Error while saving profile image", e);
		    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
		            .body(Utility.fail("Exception while saving profile image: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<byte[]> getProfileImage(Integer empNumber) {
		UserDetailsEntity user = userDetRepo.findByEmpNumber(empNumber);
		if (user != null && user.getProfileImage() != null) {
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.IMAGE_JPEG); // used to display the image in postman not as binary data
			return new ResponseEntity<>(user.getProfileImage(), headers, HttpStatus.OK);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> getProfileInfo(Integer empNumber) {

		try {
			UserDetailsEntity user = userDetRepo.findByEmpNumber(empNumber);
			GetUserProfileDto dto = new GetUserProfileDto();
			if (user == null) {
				log.info(NOTFOUND);
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}
			dto.setEmpNumber(empNumber);
			dto.setFirstName(user.getFirstName());
			dto.setLastName(user.getLastName());
			dto.setEmail(user.getEmail());
			dto.setManagerName(user.getManagerName());
			return ResponseEntity.ok(Utility.success(dto));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting profile info: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> assignEmpNumber(AssignEmpNumberDto data) {

		try {
			if (data == null) {
				return ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}
			AppEntity user = appRepo.findByEmpCode(data.getEmpCode());
			if (user == null) {
				log.info(EMPNOTFOUND);
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(EMPNOTFOUND));
			}

			if (user.getEmpNumber() != null) {
				log.info("empNumber is already present");
				return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE)
						.body(Utility.fail("employee has already present"));

			}

			user.setEmpNumber(data.getEmpNumber());
			appRepo.save(user);
			log.info("Emp Number assigned successfully");
			return ResponseEntity.ok(Utility.success("Emp Number assigned Successfully"));

		} catch (Exception e) {

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("exception while assigning Emp Number: " + e));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> getNoEmpNumberCount() {

		try {

			List<AppEntity> appList = appRepo.findNoEmpNumberData();
			if (appList == null) {
				log.info(NOTFOUND);
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}

			List<NoEmpNumberCountDto> dtoList = appList.stream().map(app -> {
				NoEmpNumberCountDto dto = new NoEmpNumberCountDto();
				dto.setEmpCode(app.getEmpCode());
				dto.setUserName(app.getUserName());
				dto.setDesignation(app.getDesignation());
				return dto;
			}).toList();
			// .collect(Collectors.toList()); used to list in the place of commented one
			Map<String, Object> response = Utility.success(dtoList);
			response.put("count", dtoList.size());
			return ResponseEntity.ok(response);

		} catch (Exception e) {

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("exception while getting noEmpNumberCount data: " + e));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> getNoSalaryCount() {

		try {

			List<UserDetailsEntity> userList = userDetRepo.findNoSalaryData();
			if (userList == null) {
				log.info(NOTFOUND);
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}

			List<NoSalaryCountDto> dtoList = userList.stream().map(app -> {
				NoSalaryCountDto dto = new NoSalaryCountDto();
				dto.setEmpCode(app.getEmpCode());
				dto.setEmpNumber(app.getEmpNumber());
				dto.setUserName(app.getDisplayName());
				dto.setGender(app.getGender());
				dto.setExperience(app.getExperience());
				return dto;
			}).toList();
//			.collect(Collectors.toList()); used to list in place of commented one
			Map<String, Object> response = Utility.success(dtoList);
			response.put("count", dtoList.size()); // Add count here
			return ResponseEntity.ok(response);

		} catch (Exception e) {

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("exception while getting noSalaryCount data: " + e));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> updatePassword(UpdatePasswordDto data) {
		try {
			if (data == null) {
				log.info(NOTFOUND);
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}

			AppEntity app = appRepo.findByEmpNumber(data.getEmpNumber());
			if (app == null) {
				log.info("EmpNumber not found");
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}

			if (!(app.getPassword().equals(passwordEncoder.encode(data.getOldPassword())))) {
				log.info("Your old password is incorrect");
				return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE)
						.body(Utility.fail("Your old password is not correct"));
			}

			if (app.getPassword().equals(passwordEncoder.encode(data.getNewPassword()))) {
				log.info("Password already exist");
				return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(Utility.fail("Password already exist"));
			}

			if (!isValidPassword(data.getNewPassword())) {
				log.info("New password does not meet complexity requirements");
				return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE)
						.body(Utility.fail("New password does not meet complexity requirements"));
			}

			app.setPassword(passwordEncoder.encode(data.getNewPassword()));
			appRepo.save(app);
			return ResponseEntity.ok(Utility.success("New Password Updated Successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("exception while updating password exception is: " + e));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> maxEmpCode() {
		try {
			Integer maxEmpCode = appRepo.findMaxEmpCodeForUserOrNullRole();

			if (maxEmpCode == null) {
				log.info(NOTFOUND);
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}

			return ResponseEntity.ok(Utility.success(maxEmpCode + 1, "Max empCode fetched successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting max empCode: " + e));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> maxEmpNumber() {
		try {
			Integer maxEmpNumber = appRepo.findMaxEmpNumber();

			if (maxEmpNumber == null) {
				log.info(NOTFOUND);
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}

			return ResponseEntity.ok(Utility.success(maxEmpNumber + 1, "Max empNumber fetched successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting max EmpNumber: " + e));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> birthdays() {

		try {

			LocalDate today = LocalDate.now();
			List<UserDetailsEntity> userList = userDetRepo.findTodaysBirthdays(today.getMonthValue(),
					today.getDayOfMonth());
			if (userList == null) {
				return ResponseEntity.ok(Utility.success("NO birthdays are available"));
			}
			List<BirthdayDto> dtoList = userList.stream().map(user -> {
				BirthdayDto dto = new BirthdayDto();
				dto.setEmpNumber(user.getEmpNumber());
				dto.setEmpName(user.getDisplayName());
				dto.setDob(user.getDateOfBirth());
				return dto;
			}).toList();

			return ResponseEntity.ok(Utility.success(dtoList));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting birthdays: " + e));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> getAnnouncements() {

		try {
			LocalDateTime today = LocalDateTime.now();
			List<Announcements> annoList = annRepo.findVisibleAnnouncements(today);

			List<GetAnnouncementsDto> dtoList = annoList.stream().map(ann -> {
				GetAnnouncementsDto dto = new GetAnnouncementsDto();
				dto.setTitle(ann.getTitle());
				dto.setMessage(ann.getMessage());
				dto.setPostedBy(ann.getPostedBy());
				return dto;
			}).toList();

			Map<String, Object> response = Utility.success(dtoList);
			response.put("count", dtoList.size());
			return ResponseEntity.ok(response);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getAnnouncements: " + e));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> createAnnouncement(CreateAnnouncementsDto data) {

		try {
			Announcements ann = null;

			if (data == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}

			ann = new Announcements();
			ann.setTitle(data.getTitle());
			ann.setMessage(data.getMessage());
			ann.setPostedBy(data.getPostedBy());
			ann.setVisibleFrom(data.getVisibleFrom());
			ann.setVisibleUntil(data.getVisibleUntil());
			ann.setCreatedBy(data.getCreatedBy());
			ann.setCreatedAt(LocalDateTime.now());
			ann.setStatus("1");
			annRepo.save(ann);

			return ResponseEntity.ok(Utility.success("Announcement Created Successfully"));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while createAnnouncement: " + e));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> getAllAnnouncements() {

		try {

			List<Announcements> annList = annRepo.getAllData();

			if (annList == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}

			List<GetAllAnnouncementsDto> dtoList = annList.stream().map(ann -> {
				GetAllAnnouncementsDto dto = new GetAllAnnouncementsDto();
				dto.setId(ann.getId());
				dto.setTitle(ann.getTitle());
				dto.setMessage(ann.getMessage());
				dto.setPostedBy(ann.getPostedBy());
				dto.setVisibleFrom(ann.getVisibleFrom());
				dto.setVisibleUntil(ann.getVisibleUntil());
				dto.setCreatedBy(ann.getCreatedBy());
				dto.setCreatedAt(ann.getCreatedAt().toLocalDate());
				return dto;
			}).toList();

			return ResponseEntity.ok(Utility.success(dtoList));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getAllAnnouncements: " + e));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> deleteAnnouncement(Integer id) {

		try {

			if (id == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}

			Announcements ann = annRepo.findAnnById(id);
			if (ann == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}
			ann.setStatus("2");
			annRepo.save(ann);

			return ResponseEntity.ok(Utility.success("Announcement Deleted Successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while deleteAnnouncement: " + e));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> sendMessage(SendMessageDto dto) {

		try {
			ChatMessages chat = null;

			if (dto == null || dto.getSender() == null || dto.getReceiver() == null || dto.getMessage() == null
					|| dto.getMessage().trim().isEmpty()) {
				return ResponseEntity.badRequest().body(Utility.fail("Missing required message data."));
			}

			chat = new ChatMessages();
			chat.setSenderEmpNumber(dto.getSender());
			chat.setReceiverEmpNumber(dto.getReceiver());
			chat.setMessage(dto.getMessage());
			chat.setTimestamp(LocalDateTime.now());
			chat.setStatus("1");
			chatRepo.save(chat);

			return ResponseEntity.ok(Utility.success("Message Sent Successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while sendMessage: " + e));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> getMessages(Integer sender, Integer receiver) {

		try {

			if (sender == null || receiver == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}

			AppEntity app = appRepo.findByEmpNumber(receiver);
			List<ChatMessages> chatList = chatRepo.getChatHistory(sender, receiver);
			if (chatList == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(Utility.fail("No Chats are found for the specific employees"));
			}

			List<GetMessagesDto> dtoList = chatList.stream().map(chat -> {
				GetMessagesDto dto = new GetMessagesDto();
				dto.setSender(chat.getSenderEmpNumber());
				dto.setReceiver(chat.getReceiverEmpNumber());
				dto.setReceiverName(app.getUserName());
				dto.setMessage(chat.getMessage());
				dto.setDate(chat.getTimestamp().toLocalDate());
				dto.setTime(chat.getTimestamp().toLocalTime());
				return dto;
			}).toList();

			return ResponseEntity.ok(Utility.success(dtoList));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getMessages: " + e));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> recentChats(Integer sender) {
	    try {
	        if (sender == null) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail("Sender not found"));
	        }

	        List<ChatMessages> chatList = chatRepo.findRecentChats(sender, PageRequest.of(0, 10));

	        if (chatList == null || chatList.isEmpty()) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail("No Chats Found"));
	        }

	        Set<Integer> uniqueEmpNumbers = new HashSet<>();
	        List<TeamMemberDto> dtoList = new ArrayList<>();

	        for (ChatMessages chat : chatList) {
	            Integer otherEmpNumber = chat.getSenderEmpNumber().equals(sender)
	                    ? chat.getReceiverEmpNumber()
	                    : chat.getSenderEmpNumber();

	            if (!uniqueEmpNumbers.contains(otherEmpNumber)) {
	                AppEntity app = appRepo.findByEmpNumber(otherEmpNumber);
	                if (app != null) {
	                    TeamMemberDto dto = new TeamMemberDto();
	                    dto.setEmpNumber(otherEmpNumber);
	                    dto.setEmpName(app.getUserName());
	                    dtoList.add(dto);
	                    uniqueEmpNumbers.add(otherEmpNumber);
	                }
	            }

	        }

	        return ResponseEntity.ok(Utility.success(dtoList));

	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(Utility.fail("Exception while recentChats: " + e));
	    }
	}


}
