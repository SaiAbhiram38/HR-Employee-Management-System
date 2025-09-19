package com.micro.org.controller;

import java.time.LocalDate;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.micro.org.common.Utility;
import com.micro.org.dto.CreateTrainingDto;
import com.micro.org.dto.TeamMemberDto;
import com.micro.org.dto.TrainingStatusDto;
import com.micro.org.service.OrganizationService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/app/org")
@Slf4j
public class OrganizationController {

	@Autowired
	OrganizationService orgService;

	@GetMapping("/getOrganizationData")
	public ResponseEntity<Map<String, Object>> getOrganizationData() {

		log.info("getOrganizationData api called");
		try {
			return orgService.getOrganizationData();
		} catch (Exception e) {
			log.info("Error in getting OrganizationData :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get OrganizationData exception is: " + e));
		}

	}

	@PostMapping("/assignManager/{userEmpNumber}/{managerEmpNumber}/{managerAssignedBy}")
	public ResponseEntity<Map<String, Object>> assignManager(@PathVariable Integer userEmpNumber,
			@PathVariable Integer managerEmpNumber, @PathVariable Integer managerAssignedBy) {

		log.info("assignManager api called");
		try {
			return orgService.assignManager(userEmpNumber, managerEmpNumber, managerAssignedBy);
		} catch (Exception e) {
			log.info("Error in assigning Manager :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get assign Manager exception is: " + e));
		}

	}

	@GetMapping("/managerTree/{empNumber}")
	public ResponseEntity<Map<String, Object>> managerTree(@PathVariable Integer empNumber) {

		log.info("managerTree api called");
		try {
			return orgService.managerTree(empNumber);
		} catch (Exception e) {
			log.info("Error in myRole :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to check managerTree exception is: " + e));
		}

	}

	@GetMapping("/getNoManagerCount")
	public ResponseEntity<Map<String, Object>> getNoManagerCount() {

		log.info("getNoManagerCount api called");
		try {
			return orgService.getNoManagerCount();
		} catch (Exception e) {
			log.info("Error in getting NoManagerCount :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get NoManagerCount exception is: " + e));
		}

	}

	@PostMapping("/createTraining")
	public ResponseEntity<Map<String, Object>> createTraining(@RequestBody CreateTrainingDto dto) {

		log.info("createTraining api called");
		try {
			return orgService.createTraining(dto);
		} catch (Exception e) {
			log.info("Error in getting createTraining :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get createTraining exception is: " + e));
		}

	}

	@GetMapping("/createdTrainingsList")
	public ResponseEntity<Map<String, Object>> createdTrainingsList() {

		log.info("createdTrainingsList api called");
		try {
			return orgService.createdTrainingsList();
		} catch (Exception e) {
			log.info("Error in getting createdTrainingsList :" + e);
			return ResponseEntity.badRequest()
					.body(Utility.fail("failed to get createdTrainingsList exception is: " + e));
		}

	}

	@PostMapping("/revokeTraining/{title}/{visibleFrom}/{startDate}/{endDate}")
	public ResponseEntity<Map<String, Object>> revokeTraining(@PathVariable String title,
			@PathVariable LocalDate visibleFrom, @PathVariable LocalDate startDate, @PathVariable LocalDate endDate) {

		log.info("revokeTraining api called");
		try {
			return orgService.revokeTraining(title, visibleFrom, startDate, endDate);
		} catch (Exception e) {
			log.info("Error in getting revokeTraining :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get revokeTraining exception is: " + e));
		}

	}

	@PostMapping("/trainingStatusChange")
	public ResponseEntity<Map<String, Object>> trainingStatusChange(@RequestBody TrainingStatusDto dto) {

		log.info("trainingStatusChange api called");
		try {
			return orgService.trainingStatusChange(dto);
		} catch (Exception e) {
			log.info("Error in trainingStatusChange :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to trainingStatusChange"));
		}

	}

	@GetMapping("/trainingsList")
	public ResponseEntity<Map<String, Object>> trainingsList() {

		log.info("trainingsList api called");
		try {
			return orgService.trainingsList();
		} catch (Exception e) {
			log.info("Error in getting trainingsList :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get trainingsList exception is: " + e));
		}

	}

	@PostMapping("/registerTraining/{title}/{startDate}/{endDate}")
	public ResponseEntity<Map<String, Object>> registerTraining(@PathVariable String title,
			@PathVariable LocalDate startDate, @PathVariable LocalDate endDate, @RequestBody TeamMemberDto dto) {

		log.info("registerTraining api called");
		try {
			return orgService.registerTraining(title, startDate, endDate, dto);
		} catch (Exception e) {
			log.info("Error in getting registerTraining :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get registerTraining exception is: " + e));
		}

	}
	
	@GetMapping("/viewRegisteredList/{title}/{startDate}/{endDate}")
	public ResponseEntity<Map<String, Object>> viewRegisteredList(@PathVariable String title,
			@PathVariable LocalDate startDate, @PathVariable LocalDate endDate) {

		log.info("viewRegisteredList api called");
		try {
			return orgService.viewRegisteredList(title, startDate, endDate);
		} catch (Exception e) {
			log.info("Error in getting viewRegisteredList :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get viewRegisteredList exception is: " + e));
		}

	}

}
