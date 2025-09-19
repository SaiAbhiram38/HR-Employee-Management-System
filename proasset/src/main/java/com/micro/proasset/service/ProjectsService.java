package com.micro.proasset.service;

import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.micro.proasset.dto.AssignTeamDto;
import com.micro.proasset.dto.CreateProjectDto;
import com.micro.proasset.dto.DeleteProjectDto;
import com.micro.proasset.dto.DeleteTeamMetDto;
import com.micro.proasset.dto.StatusDto;

public interface ProjectsService {

	ResponseEntity<Map<String, Object>> createProject(CreateProjectDto data);

	ResponseEntity<Map<String, Object>> deleteProject(DeleteProjectDto data);

	ResponseEntity<Map<String, Object>> getProjectsCreated();

	ResponseEntity<Map<String, Object>> assignTeam(AssignTeamDto data);

	ResponseEntity<Map<String, Object>> getAllEmpNumbers();

	ResponseEntity<Map<String, Object>> getAllTeammets(Integer projectId);

	ResponseEntity<Map<String, Object>> deleteTeamMet(DeleteTeamMetDto data);

	ResponseEntity<Map<String, Object>> getMyProject(Integer empNumber);

	ResponseEntity<Map<String, Object>> getAllUserEmpNumbers();

	ResponseEntity<Map<String, Object>> statusChange(StatusDto dto);

}
