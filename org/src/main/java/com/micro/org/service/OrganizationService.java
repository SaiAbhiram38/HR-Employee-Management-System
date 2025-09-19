package com.micro.org.service;

import java.time.LocalDate;
import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.micro.org.dto.CreateTrainingDto;
import com.micro.org.dto.TeamMemberDto;
import com.micro.org.dto.TrainingStatusDto;

public interface OrganizationService {

	ResponseEntity<Map<String, Object>> getOrganizationData();

	ResponseEntity<Map<String, Object>> assignManager(Integer userEmpNumber, Integer managerEmpNumber, Integer managerAssignedBy);

	ResponseEntity<Map<String, Object>> managerTree(Integer empNumber);

	ResponseEntity<Map<String, Object>> getNoManagerCount();

	ResponseEntity<Map<String, Object>> createTraining(CreateTrainingDto dto);

	ResponseEntity<Map<String, Object>> createdTrainingsList();

	ResponseEntity<Map<String, Object>> revokeTraining(String title, LocalDate visibleFrom, LocalDate startDate,
			LocalDate endDate);

	ResponseEntity<Map<String, Object>> trainingStatusChange(TrainingStatusDto dto);

	ResponseEntity<Map<String, Object>> trainingsList();

	ResponseEntity<Map<String, Object>> registerTraining(String title, LocalDate startDate, LocalDate endDate, TeamMemberDto dto);

	ResponseEntity<Map<String, Object>> viewRegisteredList(String title, LocalDate startDate, LocalDate endDate);


}
