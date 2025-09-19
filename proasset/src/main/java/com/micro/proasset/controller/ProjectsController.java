package com.micro.proasset.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.micro.proasset.common.Utility;
import com.micro.proasset.dto.AssignTeamDto;
import com.micro.proasset.dto.CreateProjectDto;
import com.micro.proasset.dto.DeleteProjectDto;
import com.micro.proasset.dto.DeleteTeamMetDto;
import com.micro.proasset.dto.StatusDto;
import com.micro.proasset.service.ProjectsService;

import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequestMapping("/app/projects")
public class ProjectsController {
	
	@Autowired
	ProjectsService proService;
	
	@PostMapping("/createProject")
	public ResponseEntity<Map<String, Object>> createProject(@RequestBody CreateProjectDto data) {

		log.info("createProject api called");
		try {
			return proService.createProject(data);
		} catch (Exception e) {
			log.info("Error in createProject :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to Create Project"));
		}

	}
	
	@PostMapping("/deleteProject")
	public ResponseEntity<Map<String, Object>> deleteProject(@RequestBody DeleteProjectDto data) {

		log.info("deleteProject api called");
		try {
			return proService.deleteProject(data);
		} catch (Exception e) {
			log.info("Error in deleteProject :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to deleteProject"));
		}

	}
	
	@GetMapping("/getProjectsCreated")
	public ResponseEntity<Map<String, Object>> getProjectsCreated() {

		log.info("getProjectsCreated api called");
		try {
			return proService.getProjectsCreated();
		} catch (Exception e) {
			log.info("Error in getProjectsCreated :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to getProjectsCreated"));
		}

	}
	
	@PostMapping("/assignTeam")
	public ResponseEntity<Map<String, Object>> assignTeam(@RequestBody AssignTeamDto data) {

		log.info("assignTeam api called");
		try {
			return proService.assignTeam(data);
		} catch (Exception e) {
			log.info("Error in assignTeam :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to assignTeam"));
		}

	}
	
	@GetMapping("/getAllEmpNumbers")
	public ResponseEntity<Map<String, Object>> getAllEmpNumbers() {

		log.info("getAllEmpNumbers api called");
		try {
			return proService.getAllEmpNumbers();
		} catch (Exception e) {
			log.info("Error in getAllEmpNumbers :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to getAllEmpNumbers"));
		}

	}
	
	@GetMapping("/getAllUserEmpNumbers")
	public ResponseEntity<Map<String, Object>> getAllUserEmpNumbers() {

		log.info("getAllUserEmpNumbers api called");
		try {
			return proService.getAllUserEmpNumbers();
		} catch (Exception e) {
			log.info("Error in getAllUserEmpNumbers :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to getAllUserEmpNumbers"));
		}

	}
	
	@GetMapping("/getAllTeammets/{projectId}")
	public ResponseEntity<Map<String, Object>> getAllTeammets(@PathVariable Integer projectId) {

		log.info("getAllTeammets api called");
		try {
			return proService.getAllTeammets(projectId);
		} catch (Exception e) {
			log.info("Error in getAllTeammets :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to getAllTeammets"));
		}

	}
	
	@PostMapping("/deleteTeamMet")
	public ResponseEntity<Map<String, Object>> deleteTeamMet(@RequestBody DeleteTeamMetDto data) {

		log.info("deleteTeamMet api called");
		try {
			return proService.deleteTeamMet(data);
		} catch (Exception e) {
			log.info("Error in deleteTeamMet :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to deleteTeamMet"));
		}

	}
	
	@GetMapping("/getMyProject/{empNumber}")
	public ResponseEntity<Map<String, Object>> getMyProject(@PathVariable Integer empNumber) {

		log.info("getMyProject api called");
		try {
			return proService.getMyProject(empNumber);
		} catch (Exception e) {
			log.info("Error in getMyProject :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to getMyProject"));
		}

	}
	
	@PostMapping("/statusChange")
	public ResponseEntity<Map<String, Object>> statusChange(@RequestBody StatusDto dto) {

		log.info("statusChange api called");
		try {
			return proService.statusChange(dto);
		} catch (Exception e) {
			log.info("Error in statusChange :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to statusChange"));
		}

	}

}
