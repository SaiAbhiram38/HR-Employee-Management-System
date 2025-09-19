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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.micro.org.common.Utility;
import com.micro.org.dto.ApplyResignationDto;
import com.micro.org.dto.ApproveRequestDto;
import com.micro.org.dto.ApproveResignationDto;
import com.micro.org.dto.LeaveCalanderDto;
import com.micro.org.dto.RegularizationApproveDto;
import com.micro.org.dto.RegularizationReqDto;
import com.micro.org.dto.UserLeaveRequestDto;
import com.micro.org.service.LeaveService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/app/org")
@Slf4j
public class LeaveController {

	@Autowired
	LeaveService leaveService;

	@PostMapping("/leaveRequest")
	public ResponseEntity<Map<String, Object>> leaveRequest(@RequestBody UserLeaveRequestDto dto) {

		log.info("leaveRequest api called");
		try {
			return leaveService.leaveRequest(dto);
		} catch (Exception e) {
			log.info("Error in getting leaveRequest :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get leaveRequest exception is: " + e));
		}

	}

	@GetMapping("/getleaveRequest/{managerEmpNumber}")
	public ResponseEntity<Map<String, Object>> getleaveRequest(@PathVariable Integer managerEmpNumber) {

		log.info("getleaveRequest api called");
		try {
			return leaveService.getleaveRequest(managerEmpNumber);
		} catch (Exception e) {
			log.info("Error in getting leaveRequest :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get leaveRequest exception is: " + e));
		}

	}

	@GetMapping("/getleavesApplied/{empNumber}")
	public ResponseEntity<Map<String, Object>> getleavesApplied(@PathVariable Integer empNumber) {

		log.info("getleavesApplied api called");
		try {
			return leaveService.getleavesApplied(empNumber);
		} catch (Exception e) {
			log.info("Error in getting leavesApplied :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get leavesApplied exception is: " + e));
		}

	}

	@PostMapping("/approveRequest")
	public ResponseEntity<Map<String, Object>> approveRequest(@RequestBody ApproveRequestDto dto) {

		log.info("approveRequest api called");
		try {
			return leaveService.approveRequest(dto);
		} catch (Exception e) {
			log.info("Error in getting approveRequest :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get approveRequest exception is: " + e));
		}

	}

	@GetMapping("/approvedRequests/{approvedBy}")
	public ResponseEntity<Map<String, Object>> approvedRequests(@PathVariable Integer approvedBy) {

		log.info("approvedRequests api called");
		try {
			return leaveService.approvedRequests(approvedBy);
		} catch (Exception e) {
			log.info("Error in getting approvedRequests :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get approvedRequests exception is: " + e));
		}

	}

	@PostMapping("/leaveCalander")
	public ResponseEntity<Map<String, Object>> leaveCalander(@RequestBody LeaveCalanderDto dto) {

		log.info("leaveCalander api called");
		try {
			return leaveService.leaveCalander(dto);
		} catch (Exception e) {
			log.info("Error in getting leaveCalander :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get leaveCalander exception is: " + e));
		}

	}

	@GetMapping("/getLeaveCalander")
	public ResponseEntity<Map<String, Object>> getLeaveCalander() {

		log.info("getLeaveCalander api called");
		try {
			return leaveService.getLeaveCalander();
		} catch (Exception e) {
			log.info("Error in getting LeaveCalander :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get LeaveCalander exception is: " + e));
		}

	}

	@PostMapping("/applyResignation")
	public ResponseEntity<Map<String, Object>> applyResignation(@RequestBody ApplyResignationDto dto) {

		log.info("applyResignation api called");
		try {
			return leaveService.applyResignation(dto);
		} catch (Exception e) {
			log.info("Error in getting applyResignation :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get applyResignation exception is: " + e));
		}

	}

	@PostMapping("/approveResignation")
	public ResponseEntity<Map<String, Object>> approveResignation(@RequestBody ApproveResignationDto dto) {

		log.info("approveResignation api called");
		try {
			return leaveService.approveResignation(dto);
		} catch (Exception e) {
			log.info("Error in getting approveResignation :" + e);
			return ResponseEntity.badRequest()
					.body(Utility.fail("failed to get approveResignation exception is: " + e));
		}

	}

	@GetMapping("/getResignationReq")
	public ResponseEntity<Map<String, Object>> getResignationReq() {

		log.info("getResignationReq api called");
		try {
			return leaveService.getResignationReq();
		} catch (Exception e) {
			log.info("Error in getting getResignationReq :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get ResignationReq exception is: " + e));
		}

	}

	@GetMapping("/getResignationStatus/{empNumber}")
	public ResponseEntity<Map<String, Object>> getResignationStatus(@PathVariable Integer empNumber) {

		log.info("getResignationStatus api called");
		try {
			return leaveService.getResignationStatus(empNumber);
		} catch (Exception e) {
			log.info("Error in getting ResignationStatus :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get ResignationStatus exception is: " + e));
		}

	}

	@GetMapping("/removeAccessList")
	public ResponseEntity<Map<String, Object>> removeAccessList() {

		log.info("removeAccessList api called");
		try {
			return leaveService.removeAccessList();
		} catch (Exception e) {
			log.info("Error in getting removeAccessList :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get removeAccessList exception is: " + e));
		}

	}
	
	@PostMapping("/removeAccess/{empNumber}")
	public ResponseEntity<Map<String, Object>> removeAccess(@PathVariable Integer empNumber) {

		log.info("removeAccess api called");
		try {
			return leaveService.removeAccess(empNumber);
		} catch (Exception e) {
			log.info("Error in getting removeAccess :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get removeAccess exception is: " + e));
		}

	}
	
	@PostMapping("/loginTime/{empNumber}")
	public ResponseEntity<Map<String, Object>> loginTime(@PathVariable Integer empNumber) {

		log.info("loginTime api called");
		try {
			return leaveService.loginTime(empNumber);
		} catch (Exception e) {
			log.info("Error in getting loginTime :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get loginTime exception is: " + e));
		}

	}
	
	@PostMapping("/logoutTime/{empNumber}")
	public ResponseEntity<Map<String, Object>> logoutTime(@PathVariable Integer empNumber) {

		log.info("logoutTime api called");
		try {
			return leaveService.logoutTime(empNumber);
		} catch (Exception e) {
			log.info("Error in getting logoutTime :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get logoutTime exception is: " + e));
		}

	}
	
	@GetMapping("/getLogInOutDetails/{empNumber}")
	public ResponseEntity<Map<String, Object>> getLogInOutDetails(@PathVariable Integer empNumber) {

		log.info("getLogInOutDetails api called");
		try {
			return leaveService.getLogInOutDetails(empNumber);
		} catch (Exception e) {
			log.info("Error in getting getLogInOutDetails :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get getLogInOutDetails exception is: " + e));
		}

	}
	
	@GetMapping("/getAttendance")
	public ResponseEntity<Map<String, Object>> getAttendance(@RequestParam Integer empNumber, @RequestParam LocalDate fromDate, @RequestParam LocalDate toDate) {

		log.info("getAttendance api called");
		try {
			return leaveService.getAttendance(empNumber, fromDate, toDate);
		} catch (Exception e) {
			log.info("Error in getting getAttendance :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get getAttendance exception is: " + e));
		}

	}
	
	@PostMapping("/raiseRegularization")
	public ResponseEntity<Map<String, Object>> raiseRegularization(@RequestBody RegularizationReqDto dto) {

		log.info("raiseRegularization api called");
		try {
			return leaveService.raiseRegularization(dto);
		} catch (Exception e) {
			log.info("Error in getting raiseRegularization :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get raiseRegularization exception is: " + e));
		}

	}
	
	@PostMapping("/approveRegularization")
	public ResponseEntity<Map<String, Object>> approveRegularization(@RequestBody RegularizationApproveDto dto) {

		log.info("approveRegularization api called");
		try {
			return leaveService.approveRegularization(dto);
		} catch (Exception e) {
			log.info("Error in getting approveRegularization :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get approveRegularization exception is: " + e));
		}

	}
	
	@GetMapping("/getRegRequest/{managerempNumber}")
	public ResponseEntity<Map<String, Object>> getRegRequest(@PathVariable Integer managerempNumber) {

		log.info("getRegRequest api called");
		try {
			return leaveService.getRegRequest(managerempNumber);
		} catch (Exception e) {
			log.info("Error in getting getRegRequest :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get getRegRequest exception is: " + e));
		}

	}
	
	@GetMapping("/getApprovedReq/{approvedBy}")
	public ResponseEntity<Map<String, Object>> getApprovedReq(@PathVariable String approvedBy) {

		log.info("getApprovedReq api called");
		try {
			return leaveService.getApprovedReq(approvedBy);
		} catch (Exception e) {
			log.info("Error in getting getApprovedReq :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get getApprovedReq exception is: " + e));
		}

	}
	
	@GetMapping("/checkApprovalStatus/{empNumber}")
	public ResponseEntity<Map<String, Object>> checkApprovalStatus(@PathVariable Integer empNumber) {

		log.info("checkApprovalStatus api called");
		try {
			return leaveService.checkApprovalStatus(empNumber);
		} catch (Exception e) {
			log.info("Error in getting checkApprovalStatus :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get checkApprovalStatus exception is: " + e));
		}

	}
	
	@GetMapping("/getSeparatedData")
	public ResponseEntity<Map<String, Object>> getSeparatedData() {

		log.info("getSeparatedData api called");
		try {
			return leaveService.getSeparatedData();
		} catch (Exception e) {
			log.info("Error in getting getAttendance :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to getSeparatedData exception is: " + e));
		}

	}
	
	@GetMapping("/ResApprovedListList")
	public ResponseEntity<Map<String, Object>> ResApprovedListList() {

		log.info("ResApprovedListList api called");
		try {
			return leaveService.ResApprovedListList();
		} catch (Exception e) {
			log.info("Error in getting ResApprovedListList :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get ResApprovedListList exception is: " + e));
		}

	}
	
	@PostMapping("/revokeResignation/{empNumber}")
	public ResponseEntity<Map<String, Object>> revokeResignation(@PathVariable Integer empNumber) {

		log.info("revokeResignation api called");
		try {
			return leaveService.revokeResignation(empNumber);
		} catch (Exception e) {
			log.info("Error in getting revokeResignation :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get revokeResignation exception is: " + e));
		}

	}
	
	@PostMapping("/revokeLeave/{empNumber}/{startDate}/{endDate}")
	public ResponseEntity<Map<String, Object>> revokeLeave(@PathVariable Integer empNumber, @PathVariable LocalDate startDate, @PathVariable LocalDate endDate) {

		log.info("revokeLeave api called");
		try {
			return leaveService.revokeLeave(empNumber, startDate, endDate);
		} catch (Exception e) {
			log.info("Error in getting revokeLeave :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to get revokeLeave exception is: " + e));
		}

	}
	
	
}
