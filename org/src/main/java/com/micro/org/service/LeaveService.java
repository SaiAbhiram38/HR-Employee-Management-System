package com.micro.org.service;

import java.time.LocalDate;
import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.micro.org.dto.ApplyResignationDto;
import com.micro.org.dto.ApproveRequestDto;
import com.micro.org.dto.ApproveResignationDto;
import com.micro.org.dto.LeaveCalanderDto;
import com.micro.org.dto.RegularizationApproveDto;
import com.micro.org.dto.RegularizationReqDto;
import com.micro.org.dto.UserLeaveRequestDto;


public interface LeaveService {
	
	ResponseEntity<Map<String, Object>> leaveRequest(UserLeaveRequestDto dto);

	ResponseEntity<Map<String, Object>> getleaveRequest(Integer managerEmpNumber);

	ResponseEntity<Map<String, Object>> getleavesApplied(Integer empNumber);

	ResponseEntity<Map<String, Object>> approveRequest(ApproveRequestDto dto);

	ResponseEntity<Map<String, Object>> approvedRequests(Integer approvedBy);

	ResponseEntity<Map<String, Object>> leaveCalander(LeaveCalanderDto dto);

	ResponseEntity<Map<String, Object>> getLeaveCalander();

	ResponseEntity<Map<String, Object>> applyResignation(ApplyResignationDto dto);

	ResponseEntity<Map<String, Object>> approveResignation(ApproveResignationDto dto);

	ResponseEntity<Map<String, Object>> getResignationReq();

	ResponseEntity<Map<String, Object>> getResignationStatus(Integer empNumber);

	ResponseEntity<Map<String, Object>> removeAccessList();

	ResponseEntity<Map<String, Object>> removeAccess(Integer empNumber);

	ResponseEntity<Map<String, Object>> loginTime(Integer empNumber);

	ResponseEntity<Map<String, Object>> logoutTime(Integer empNumber);

	ResponseEntity<Map<String, Object>> getLogInOutDetails(Integer empNumber);

	ResponseEntity<Map<String, Object>> getAttendance(Integer empNumber, LocalDate fromDate, LocalDate toDate);

	ResponseEntity<Map<String, Object>> raiseRegularization(RegularizationReqDto dto);

	ResponseEntity<Map<String, Object>> approveRegularization(RegularizationApproveDto dto);

	ResponseEntity<Map<String, Object>> getRegRequest(Integer managerempNumber);

	ResponseEntity<Map<String, Object>> getApprovedReq(String approvedBy);

	ResponseEntity<Map<String, Object>> checkApprovalStatus(Integer empNumber);

	ResponseEntity<Map<String, Object>> getSeparatedData();

	ResponseEntity<Map<String, Object>> ResApprovedListList();

	ResponseEntity<Map<String, Object>> revokeResignation(Integer empNumber);

	ResponseEntity<Map<String, Object>> revokeLeave(Integer empNumber, LocalDate startDate, LocalDate endDate);


}
