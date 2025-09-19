package com.micro.main.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.micro.main.common.Utility;
import com.micro.main.dto.AppDto;
import com.micro.main.dto.AssignEmpNumberDto;
import com.micro.main.dto.CreateAnnouncementsDto;
import com.micro.main.dto.SendMessageDto;
import com.micro.main.dto.UpdatePasswordDto;
import com.micro.main.dto.UserDetailsDto;
import com.micro.main.dto.UserProfileDto;
import com.micro.main.service.AppService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/app")
@Slf4j
public class AppController {
	
	@Autowired
	AppService service;

	@PostMapping("/register")
	public ResponseEntity<Map<String, Object>> createUser(@RequestBody AppDto data) {

		log.info("register api called");
		try {
			return service.createUser(data);
		} catch (Exception e) {
			log.info("Error in create user :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to Create user"));
		}

	}
	
	@PostMapping("/login")
	public ResponseEntity<Map<String, Object>> loginUser(@RequestBody AppDto data) {

		log.info("login api called");
		try {
			return service.loginUser(data);
		} catch (Exception e) {
			log.info("Error in login user :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to login user"));
		}

	}
	
	@PostMapping("/assignRole")
	public ResponseEntity<Map<String, Object>> assignRole(@RequestBody AppDto data) {

		log.info("assignRole api called");
		try {
			return service.assignRole(data);
		} catch (Exception e) {
			log.info("Error in assigning role :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to assign role"));
		}

	}
	
	@GetMapping("/myRole/{empNumber}")
	public ResponseEntity<Map<String, Object>> myRole(@PathVariable Integer empNumber) {

		log.info("myRole api called");
		try {
			return service.myRole(empNumber);
		} catch (Exception e) {
			log.info("Error in myRole :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to check myRole exception is: "+e));
		}

	}
	
	@PostMapping("/savePersonalInfo")
	public ResponseEntity<Map<String, Object>> savePersonalInfo(@RequestBody UserDetailsDto data) {
	    log.info("savePersonalInfo api called");
	    try {
	        return service.savePersonalInfo(data);
	    } catch (Exception e) {
	        log.info("Error in saving personal info :" + e);
	        return ResponseEntity.badRequest().body(Utility.fail("failed to save personal info"));
	    }
	}

	
	@GetMapping("/getPersonalInfo/{empNumber}")
	public ResponseEntity<Map<String, Object>> getPersonalInfo(@PathVariable Integer empNumber) {

		log.info("getPersonalInfo api called");
		try {
			return service.getPersonalInfo(empNumber);
		} catch (Exception e) {
			log.info("Error in getting PersonalInfo :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get PersonalInfo exception is: "+e));
		}

	}
	
	@PostMapping("/assignSalary")
	public ResponseEntity<Map<String, Object>> assignSalary(@RequestBody UserDetailsDto data) {

		log.info("assignSalary api called");
		try {
			return service.assignSalary(data);
		} catch (Exception e) {
			log.info("Error in assigning salary :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to assign salary"));
		}

	}
	
	@GetMapping("/getNoRoleCount")
	public ResponseEntity<Map<String, Object>> getNoRoleCount() {

		log.info("getNoRoleCount api called");
		try {
			return service.getNoRoleCount();
		} catch (Exception e) {
			log.info("Error in getting NoRoleCount :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get NoRoleCount exception is: "+e));
		}

	}
	
	@PostMapping(value = "/saveProfileImage")
	public ResponseEntity<Map<String, Object>> saveProfileImage(
	        @ModelAttribute UserProfileDto dto) {

	    log.info("saveProfileImage API called");

	    try {
	        return service.saveProfileImage(dto);
	    } catch (Exception e) {
	        log.info("Error in saving ProfileImage: " + e);
	        return ResponseEntity.badRequest()
	                .body(Utility.fail("Failed to save profile image. Exception: " + e.getMessage()));
	    }
	}
	
	
	@GetMapping("/getProfileImage/{empNumber}")
	public ResponseEntity<byte[]> getProfileImage(@PathVariable Integer empNumber) {

	    log.info("getProfileImage API called");
	    try {
	        return service.getProfileImage(empNumber);
	    } catch (Exception e) {
	        log.error("Error in getting profile image: " + e.getMessage(), e);
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
	    }
	}
	
	@GetMapping("/getProfileInfo/{empNumber}")
	public ResponseEntity<Map<String, Object>> getProfileInfo(@PathVariable Integer empNumber) {

		log.info("getProfileInfo api called");
		try {
			return service.getProfileInfo(empNumber);
		} catch (Exception e) {
			log.info("Error in getting ProfileInfo :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get ProfileInfo exception is: "+e));
		}

	}
	
	@PostMapping("/assignEmpNumber")
	public ResponseEntity<Map<String, Object>> assignEmpNumber(@RequestBody AssignEmpNumberDto data) {

		log.info("assignRole api called");
		try {
			return service.assignEmpNumber(data);
		} catch (Exception e) {
			log.info("Error in assigning role :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to assign empNumber"));
		}

	}
	
	@GetMapping("/getNoEmpNumberCount")
	public ResponseEntity<Map<String, Object>> getNoEmpNumberCount() {

		log.info("getNoEmpNumberCount api called");
		try {
			return service.getNoEmpNumberCount();
		} catch (Exception e) {
			log.info("Error in getting NoEmpNumberCount :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get NoEmpNumberCount exception is: "+e));
		}

	}
	
	@GetMapping("/getNoSalaryCount")
	public ResponseEntity<Map<String, Object>> getNoSalaryCount() {

		log.info("getNoSalaryCount api called");
		try {
			return service.getNoSalaryCount();
		} catch (Exception e) {
			log.info("Error in getting NoSalaryCount :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get NoSalaryCount exception is: "+e));
		}

	}
	
	@PostMapping("/updatePassword")
	public ResponseEntity<Map<String, Object>> updatePassword(@RequestBody UpdatePasswordDto data) {

		log.info("updatePassword api called");
		try {
			return service.updatePassword(data);
		} catch (Exception e) {
			log.info("Error in updatePassword :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to updatePassword exception is: "+e));
		}

	}
	
	@GetMapping("/maxEmpCode")
	public ResponseEntity<Map<String, Object>> maxEmpCode() {

		log.info("maxEmpCode api called");
		try {
			return service.maxEmpCode();
		} catch (Exception e) {
			log.info("Error in getting maxEmpCode :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get maxEmpCode exception is: "+e));
		}

	}
	
	@GetMapping("/maxEmpNumber")
	public ResponseEntity<Map<String, Object>> maxEmpNumber() {

		log.info("maxEmpNumber api called");
		try {
			return service.maxEmpNumber();
		} catch (Exception e) {
			log.info("Error in getting maxEmpNumber :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get maxEmpNumber exception is: "+e));
		}

	}
	
	@GetMapping("/birthdays")
	public ResponseEntity<Map<String, Object>> birthdays() {

		log.info("birthdays api called");
		try {
			return service.birthdays();
		} catch (Exception e) {
			log.info("Error in getting birthdays :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get birthdays exception is: "+e));
		}

	}
	
	@GetMapping("/getAnnouncements")
	public ResponseEntity<Map<String, Object>> getAnnouncements() {

		log.info("birthdays api called");
		try {
			return service.getAnnouncements();
		} catch (Exception e) {
			log.info("Error in getting Announcements :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get Announcements exception is: "+e));
		}

	}
	
	@PostMapping("/createAnnouncement")
	public ResponseEntity<Map<String, Object>> createAnnouncement(@RequestBody CreateAnnouncementsDto data) {

		log.info("createAnnouncement api called");
		try {
			return service.createAnnouncement(data);
		} catch (Exception e) {
			log.info("Error in createAnnouncement :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to createAnnouncement exception is: "+e));
		}

	}
	
	@GetMapping("/getAllAnnouncements")
	public ResponseEntity<Map<String, Object>> getAllAnnouncements() {

		log.info("getAllAnnouncements api called");
		try {
			return service.getAllAnnouncements();
		} catch (Exception e) {
			log.info("Error in getting AllAnnouncements :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to getAllAnnouncements exception is: "+e));
		}

	}
	
	@PostMapping("/deleteAnnouncement/{id}")
	public ResponseEntity<Map<String, Object>> deleteAnnouncement(@PathVariable Integer id) {

		log.info("deleteAnnouncement api called");
		try {
			return service.deleteAnnouncement(id);
		} catch (Exception e) {
			log.info("Error in deleteAnnouncement :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to deleteAnnouncement exception is: "+e));
		}

	}
	
	@PostMapping("/sendMessage")
	public ResponseEntity<Map<String, Object>> sendMessage(@RequestBody SendMessageDto dto) {

		log.info("sendMessage api called");
		try {
			return service.sendMessage(dto);
		} catch (Exception e) {
			log.info("Error in sendMessage :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to sendMessage exception is: "+e));
		}

	}
	
	@GetMapping("/getMessages")
	public ResponseEntity<Map<String, Object>> getMessages(@RequestParam Integer sender, @RequestParam Integer receiver) {

		log.info("getMessages api called");
		try {
			return service.getMessages(sender, receiver);
		} catch (Exception e) {
			log.info("Error in getting getMessages :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to getMessages exception is: "+e));
		}

	}
	
	@GetMapping("/recentChats/{sender}")
	public ResponseEntity<Map<String, Object>> recentChats(@PathVariable Integer sender) {

		log.info("recentChats api called");
		try {
			return service.recentChats(sender);
		} catch (Exception e) {
			log.info("Error in getting recentChats :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to recentChats exception is: "+e));
		}

	}

}