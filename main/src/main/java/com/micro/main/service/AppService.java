package com.micro.main.service;

import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.micro.main.dto.AppDto;
import com.micro.main.dto.AssignEmpNumberDto;
import com.micro.main.dto.CreateAnnouncementsDto;
import com.micro.main.dto.SendMessageDto;
import com.micro.main.dto.UpdatePasswordDto;
import com.micro.main.dto.UserDetailsDto;
import com.micro.main.dto.UserProfileDto;

public interface AppService {

	ResponseEntity<Map<String, Object>> createUser(AppDto data);

	ResponseEntity<Map<String, Object>> loginUser(AppDto data);

	ResponseEntity<Map<String, Object>> assignRole(AppDto data);

	ResponseEntity<Map<String, Object>> myRole(Integer empNumber);

	ResponseEntity<Map<String, Object>> savePersonalInfo(UserDetailsDto data);

	ResponseEntity<Map<String, Object>> getPersonalInfo(Integer empNumber);

	ResponseEntity<Map<String, Object>> assignSalary(UserDetailsDto data);

	ResponseEntity<Map<String, Object>> getNoRoleCount();

	ResponseEntity<Map<String, Object>> saveProfileImage(UserProfileDto dto);

	ResponseEntity<byte[]> getProfileImage(Integer empNumber);

	ResponseEntity<Map<String, Object>> getProfileInfo(Integer empNumber);

	ResponseEntity<Map<String, Object>> assignEmpNumber(AssignEmpNumberDto data);

	ResponseEntity<Map<String, Object>> getNoEmpNumberCount();

	ResponseEntity<Map<String, Object>> getNoSalaryCount();

	ResponseEntity<Map<String, Object>> updatePassword(UpdatePasswordDto data);

	ResponseEntity<Map<String, Object>> maxEmpCode();

	ResponseEntity<Map<String, Object>> maxEmpNumber();

	ResponseEntity<Map<String, Object>> birthdays();

	ResponseEntity<Map<String, Object>> getAnnouncements();

	ResponseEntity<Map<String, Object>> createAnnouncement(CreateAnnouncementsDto data);

	ResponseEntity<Map<String, Object>> getAllAnnouncements();

	ResponseEntity<Map<String, Object>> deleteAnnouncement(Integer id);

	ResponseEntity<Map<String, Object>> sendMessage(SendMessageDto dto);

	ResponseEntity<Map<String, Object>> getMessages(Integer sender, Integer receiver);

	ResponseEntity<Map<String, Object>> recentChats(Integer sender);

}
