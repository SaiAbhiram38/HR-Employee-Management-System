package com.micro.org.serviceimpl;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.micro.org.common.Utility;
import com.micro.org.dto.ApplyResignationDto;
import com.micro.org.dto.ApproveRequestDto;
import com.micro.org.dto.ApproveResignationDto;
import com.micro.org.dto.ApprovedRegDto;
import com.micro.org.dto.AttendanceDto;
import com.micro.org.dto.CheckApprovalStatusDto;
import com.micro.org.dto.LeaveApprovedDto;
import com.micro.org.dto.LeaveCalanderDto;
import com.micro.org.dto.LeaveRequestDto;
import com.micro.org.dto.LoginLogoutDto;
import com.micro.org.dto.RegRequestDto;
import com.micro.org.dto.RegularizationApproveDto;
import com.micro.org.dto.RegularizationReqDto;
import com.micro.org.dto.ResignationListDto;
import com.micro.org.dto.SeparatedDto;
import com.micro.org.dto.UserLeaveRequestDto;
import com.micro.org.dto.UserResignationDataDto;
import com.micro.org.entity.AppEntity;
import com.micro.org.entity.AssetRequest;
import com.micro.org.entity.AttendanceRegularizationRequest;
import com.micro.org.entity.EmpAttendance;
import com.micro.org.entity.EmpLeaveCalander;
import com.micro.org.entity.EmpLeaveRequest;
import com.micro.org.entity.EmpResignationRequest;
import com.micro.org.entity.ProjectTeam;
import com.micro.org.entity.UserDetailsEntity;
import com.micro.org.repository.AppRepository;
import com.micro.org.repository.AssetRequestRepository;
import com.micro.org.repository.AttendanceRegularizationRequestRepository;
import com.micro.org.repository.EmpAttendanceRepository;
import com.micro.org.repository.EmpLeaveCalanderRepository;
import com.micro.org.repository.EmpLeaveRequestRepository;
import com.micro.org.repository.EmpResignationRequestRepository;
import com.micro.org.repository.ProjectTeamRepository;
import com.micro.org.repository.UserDetailsRepository;
import com.micro.org.service.LeaveService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class LeaveServiceImpl implements LeaveService {

	@Autowired
	AppRepository appRepo;

	@Autowired
	UserDetailsRepository userRepo;

	@Autowired
	EmpLeaveRequestRepository empReqRepo;

	@Autowired
	EmpLeaveCalanderRepository calRepo;

	@Autowired
	EmpResignationRequestRepository resRepo;

	@Autowired
	EmpAttendanceRepository attRepo;

	@Autowired
	AttendanceRegularizationRequestRepository arrRepo;

	@Autowired
	ProjectTeamRepository teamRepo;
	
	@Autowired
	AssetRequestRepository assRepo;

	private static final String NOTFOUND = "No data found";
	private static final String EMPNOTFOUND = "Employee not found";
	private static final String PENDING = "PENDING";
	private static final String APPROVED = "APPROVED";
	private static final String REJECTED = "REJECTED";
	private static final String ABESNT = "Absent";
	private static final String PRESENT = "Present";

	@Override
	public ResponseEntity<Map<String, Object>> leaveRequest(UserLeaveRequestDto dto) {

		try {
			if (dto == null) {
				log.info(NOTFOUND);
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}

			UserDetailsEntity userDet = userRepo.findByEmpNumber(dto.getEmpNumber());
			if (userDet == null) {
				log.info(EMPNOTFOUND);
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(EMPNOTFOUND));
			}

			if (userDet.getManagerECode() == null && userDet.getManagerName() == null) {

				return ResponseEntity.badRequest().body(Utility.fail("You can apply leave after manager is assigned"));
			}

			EmpLeaveRequest empLeave = empReqRepo.compareSandEDates(dto.getStartDate(), dto.getEndDate());
			if (empLeave == null) {
				empLeaveDet(new EmpLeaveRequest(), userDet, dto);
				return ResponseEntity.ok(Utility.success("Leave Request Sent Successfully"));
			}

			if (empLeave.getStartDate().equals(dto.getStartDate()) && empLeave.getEndDate().equals(dto.getEndDate())) {

				return ResponseEntity.ok(Utility.success("Leave already applied for the given dates"));

			}
			empLeaveDet(new EmpLeaveRequest(), userDet, dto);
			return ResponseEntity.ok(Utility.success("Leave Request Sent Successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while saving leaveRequest: " + e.getMessage()));
		}

	}

	private void empLeaveDet(EmpLeaveRequest emp, UserDetailsEntity userDet, UserLeaveRequestDto dto) {

		emp.setEmpCode(userDet.getEmpCode());
		emp.setEmpNumber(dto.getEmpNumber());
		emp.setDisplayName(dto.getDisplayName());
		emp.setManagerEmpNumber(userDet.getManagerECode());
		emp.setLeaveType(dto.getLeaveType().toUpperCase());
		emp.setStartDate(dto.getStartDate());
		emp.setEndDate(dto.getEndDate());
		emp.setDayPeriod(dto.getDayPeriod().toUpperCase());
		emp.setUserComments(dto.getUserComments());
		emp.setApprovalStatus(PENDING);
		emp.setStatus("1");
		emp.setCreatedOn(LocalDateTime.now());
		empReqRepo.save(emp);
	}

	@Override
	public ResponseEntity<Map<String, Object>> getleaveRequest(Integer managerEmpNumber) {

		try {

			List<EmpLeaveRequest> reqList = empReqRepo.getAllData(managerEmpNumber);
			if (reqList == null) {
				log.info(NOTFOUND);
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}

			List<LeaveRequestDto> leaveList = reqList.stream().map(leaveData -> {

				LeaveRequestDto dto = new LeaveRequestDto();
				dto.setId(leaveData.getId());
				dto.setEmpCode(leaveData.getEmpCode());
				dto.setEmpNumber(leaveData.getEmpNumber());
				dto.setDisplayName(leaveData.getDisplayName());
				dto.setManagerEmpNumber(leaveData.getManagerEmpNumber());
				dto.setLeaveType(leaveData.getLeaveType());
				dto.setStartDate(leaveData.getStartDate());
				dto.setEndDate(leaveData.getEndDate());
				dto.setDayPeriod(leaveData.getDayPeriod());
				dto.setUserComments(leaveData.getUserComments());
				dto.setApprovalStatus(leaveData.getApprovalStatus());
				return dto;
			}).toList();
			return ResponseEntity.ok(Utility.success(leaveList));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while fetching leave Request: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> getleavesApplied(Integer empNumber) {

		try {

			List<EmpLeaveRequest> reqList = empReqRepo.getByEmpNumber(empNumber);
			if (reqList == null) {
				log.info(NOTFOUND);
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}

			List<LeaveRequestDto> leaveList = reqList.stream().map(leaveData -> {

				LeaveRequestDto dto = new LeaveRequestDto();
				dto.setId(leaveData.getId());
				dto.setEmpCode(leaveData.getEmpCode());
				dto.setEmpNumber(leaveData.getEmpNumber());
				dto.setDisplayName(leaveData.getDisplayName());
				dto.setManagerEmpNumber(leaveData.getManagerEmpNumber());
				dto.setLeaveType(leaveData.getLeaveType());
				dto.setStartDate(leaveData.getStartDate());
				dto.setEndDate(leaveData.getEndDate());
				dto.setDayPeriod(leaveData.getDayPeriod());
				dto.setUserComments(leaveData.getUserComments());
				dto.setApprovedBy(leaveData.getApprovedBy());
				dto.setApprovalComments(leaveData.getApprovalComments());
				dto.setApprovalStatus(leaveData.getApprovalStatus());
				return dto;
			}).toList();
			return ResponseEntity.ok(Utility.success(leaveList));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while fetching leaves applied: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> approveRequest(ApproveRequestDto dto) {

		try {
			if (dto == null || dto.getId() == null) {
				log.info(NOTFOUND);
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail("Invalid request data"));
			}

			UserDetailsEntity userDet = userRepo.findByEmpNumber(dto.getManagerEmpNumber());
			if (userDet == null) {
				log.info("Manager not found");
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail("Manager not found"));
			}

			EmpLeaveRequest optionalEmp = empReqRepo.findById(dto.getId()).orElse(null);
			if (optionalEmp == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail("Leave request not found"));
			}

			EmpLeaveRequest emp = optionalEmp;

			if (!emp.getManagerEmpNumber().equals(dto.getManagerEmpNumber())) {
				return ResponseEntity.status(HttpStatus.FORBIDDEN)
						.body(Utility.fail("You are not authorized to approve this request"));
			}

			emp.setApprovalComments(dto.getApprovalComments());
			emp.setApprovedBy(dto.getManagerEmpNumber());
			emp.setApprovedOn(LocalDateTime.now());
			emp.setApprovalStatus(dto.getApprovalStatus());

			empReqRepo.save(emp);

			return ResponseEntity.ok(Utility.success("Leave Request Approved successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while approving leave request: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> approvedRequests(Integer approvedBy) {

		try {

			List<EmpLeaveRequest> reqList = empReqRepo.getApprovedData(approvedBy);

			if (reqList == null) {
				log.info(NOTFOUND);
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail("Invalid request data"));
			}

			List<LeaveApprovedDto> leaveList = reqList.stream().map(leaveData -> {

				LeaveApprovedDto dto = new LeaveApprovedDto();
				dto.setEmpNumber(leaveData.getEmpNumber());
				dto.setDisplayName(leaveData.getDisplayName());
				dto.setLeaveType(leaveData.getLeaveType());
				dto.setStartDate(leaveData.getStartDate());
				dto.setEndDate(leaveData.getEndDate());
				dto.setDayPeriod(leaveData.getDayPeriod());
				dto.setUserComments(leaveData.getUserComments());
				dto.setApprovalComments(leaveData.getApprovalComments());
				dto.setApprovedOn(leaveData.getApprovedOn().toLocalDate());
				dto.setApprovalStatus(leaveData.getApprovalStatus());

				return dto;
			}).toList();
			return ResponseEntity.ok(Utility.success(leaveList));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting approved leave request: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> leaveCalander(LeaveCalanderDto dto) {

		try {
			if (dto == null) {
				log.info(NOTFOUND);
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}

			EmpLeaveCalander leaveCalander = new EmpLeaveCalander();

			leaveCalander.setLeaveDate(dto.getLeaveDate());
			leaveCalander.setLeaveDay(dto.getLeaveDay());
			leaveCalander.setLeaveYear(dto.getLeaveYear());
			leaveCalander.setLeaveDescription(dto.getLeaveDescription());
			leaveCalander.setStatus("1");
			leaveCalander.setCreatedOn(LocalDateTime.now());

			calRepo.save(leaveCalander);
			return ResponseEntity.ok(Utility.success("Leave Calander updated successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while saving leave calander: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> getLeaveCalander() {

		try {

			List<EmpLeaveCalander> leaveCalanderList = calRepo.getAllData();

			if (leaveCalanderList == null) {
				log.info(NOTFOUND);
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}

			List<LeaveCalanderDto> dtoList = leaveCalanderList.stream().map(calander -> {

				LeaveCalanderDto dto = new LeaveCalanderDto();
				dto.setLeaveDate(calander.getLeaveDate());
				dto.setLeaveDay(calander.getLeaveDay());
				dto.setLeaveDescription(calander.getLeaveDescription());
				return dto;
			}).toList();

			return ResponseEntity.ok(Utility.success(dtoList));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting leave calander: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> applyResignation(ApplyResignationDto dto) {

		try {
			EmpResignationRequest empResReq = null;
			if (dto == null) {
				log.info(NOTFOUND);
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}

			if (dto.getResignationDate().isBefore(LocalDate.now())) {
				return ResponseEntity.ok(Utility.success("Cannot Apply Resignation For the given date"));
			}

			empResReq = resRepo.findByEmpNumberandPenStatus(dto.getEmpNumber());
			if (empResReq != null) {
				return ResponseEntity.ok(Utility.success("Resignation Is Already applied"));
			}

			empResReq = new EmpResignationRequest();
			empResReq.setEmpNumber(dto.getEmpNumber());
			empResReq.setDisplayName(dto.getDisplayName());
			empResReq.setResignationDate(dto.getResignationDate());
			empResReq.setRequestStatus(PENDING);
			empResReq.setComments(dto.getComments());
			empResReq.setSubmittedOn(LocalDateTime.now());
			empResReq.setStatus("1");
			resRepo.save(empResReq);
			return ResponseEntity.ok(Utility.success("Resignation Submitted Successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while applying resignation: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> approveResignation(ApproveResignationDto dto) {

		try {
			if (dto == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}
			String status = PENDING;

			EmpResignationRequest resReq = resRepo.findByEmpNumberAndReqStatus(dto.getEmpNumber(), status);
			if (resReq == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND)
						.body(Utility.fail("No resignation is submitted by the given empNumber"));
			}

			resReq.setLastWorkingDay(dto.getLastWorkingDay());
			resReq.setApprovalComments(dto.getApprovalComments());
			resReq.setApprovedBy(dto.getApprovedBy());
			resReq.setRequestStatus(dto.getRequestStatus().toUpperCase());
			resReq.setApprovedOn(LocalDateTime.now());
			resRepo.save(resReq);
			return ResponseEntity.ok(Utility.success("Action performed successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while approving resignation: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> getResignationReq() {

		try {
			List<EmpResignationRequest> resReqList = resRepo.getAllData();
			if (resReqList == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}
			List<ResignationListDto> resDtoList = resReqList.stream().map(resReq -> {

				ResignationListDto dto = new ResignationListDto();
				dto.setEmpNumber(resReq.getEmpNumber());
				dto.setDisplayName(resReq.getDisplayName());
				dto.setResignationDate(resReq.getResignationDate());
				dto.setComments(resReq.getComments());
				dto.setRequestStatus(resReq.getRequestStatus());
				return dto;

			}).toList();
			Map<String, Object> response = Utility.success(resDtoList);
			response.put("count", resDtoList.size());
			return ResponseEntity.ok(response);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting ResignationReq: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> getResignationStatus(Integer empNumber) {
		try {
			if (empNumber == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}
			List<UserResignationDataDto> resDtoList = null;
			List<EmpResignationRequest> resReqList = resRepo.getByEmpNumber(empNumber);
			UserDetailsEntity user = userRepo.findByEmpNumber(empNumber);

			if (resReqList != null && user != null) {
				resDtoList = resReqList.stream().map(resReq -> {
					UserResignationDataDto resDto = new UserResignationDataDto();
					UserDetailsEntity approver = userRepo.findByEmpNumber(resReq.getApprovedBy());

					resDto.setEmpCode(user.getEmpCode());
					resDto.setEmpNumber(empNumber);
					resDto.setDisplayName(resReq.getDisplayName());
					resDto.setResignationDate(resReq.getResignationDate());
					resDto.setComments(resReq.getComments());
					resDto.setSubmittedOn(resReq.getSubmittedOn().toLocalDate());
					resDto.setLastWorkingDay(resReq.getLastWorkingDay());
					resDto.setApprovalComments(resReq.getApprovalComments());
					if (approver != null) {
						resDto.setApproverName(approver.getManagerName());
					}
					if (resReq.getApprovedOn() != null) {
						LocalDate approvedDate = resReq.getApprovedOn().toLocalDate();
						resDto.setApprovedOn(approvedDate);
					}
					resDto.setRequestStatus(resReq.getRequestStatus());
					return resDto;
				}).toList();
			}
			return ResponseEntity.ok(Utility.success(resDtoList));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting resignationStatus: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> removeAccessList() {

		try {
			LocalDate today = LocalDate.now();
			Map<String, Object> response = new HashMap<>();
			List<EmpResignationRequest> resReqList = resRepo.getLwdData(today);

			if (resReqList != null) {
				List<ResignationListDto> resDtoList = resReqList.stream().map(resReq -> {
					ResignationListDto resDto = new ResignationListDto();

					resDto.setEmpNumber(resReq.getEmpNumber());
					resDto.setDisplayName(resReq.getDisplayName());
					resDto.setResignationDate(resReq.getResignationDate());
					resDto.setComments(resReq.getComments());
					resDto.setRequestStatus(resReq.getRequestStatus());
					return resDto; 
				}).toList();
				response = Utility.success(resDtoList);
				response.put("count", resDtoList.size());
			}

			return ResponseEntity.ok(response);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting resignationStatus: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> removeAccess(Integer empNumber) {

		try {
			LocalDate today = LocalDate.now();
			if (empNumber == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}
			EmpResignationRequest resReq = resRepo.findByEmpNumberandLWD(empNumber, today);

			if (resReq == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}

			AppEntity app = appRepo.findByEmpNumber(empNumber);
			app.setStatus("2");
			appRepo.save(app);

			UserDetailsEntity user = userRepo.findByEmpNumber(empNumber);
			user.setStatus("2");
			userRepo.save(user);

			EmpResignationRequest emp = resRepo.findByEmpNumberandLWD(empNumber, today);
			emp.setStatus("2");
			resRepo.save(emp);

			List<ProjectTeam> teamList = teamRepo.getByEmpNumber(empNumber);
			for (ProjectTeam team : teamList) {
				team.setStatus("2");
			}
			teamRepo.saveAll(teamList);
			
			List<AssetRequest> assList = assRepo.getByEmpnumber(empNumber);
			for (AssetRequest ass : assList) {
				ass.setStatus("2");
			}
			assRepo.saveAll(assList);

			return ResponseEntity.ok(Utility.success("User Removed Successfully"));
		}

		catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting removeAccess: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> loginTime(Integer empNumber) {

		try {
			LocalDate today = LocalDate.now();

			EmpAttendance attend = attRepo.findByEmpNumberAndDate(empNumber, today);

			if (attend == null) {

				EmpAttendance attendance = new EmpAttendance();
				attendance.setEmpNumber(empNumber);
				attendance.setDate(today);
				attendance.setLoginTime(LocalDateTime.now().toLocalTime());
				attendance.setAttendanceStatus(ABESNT);
				attendance.setStatus("1");
				attendance.setCreatedOn(LocalDateTime.now());
				attRepo.save(attendance);

				return ResponseEntity.ok(Utility.success("Attendance Started!!"));
			}
			return ResponseEntity.badRequest().body(Utility.fail("Attendance already started"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting loginTime: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> logoutTime(Integer empNumber) {

		try {
			LocalDate today = LocalDate.now();

			EmpAttendance attend = attRepo.findByEmpNumberAndDate(empNumber, today);

			if (attend != null) {

				EmpAttendance att = attend;
				if (attend.getLogoutTime() != null) {
					return ResponseEntity.ok(Utility.success("Attendance already ended"));
				}
				LocalDateTime logout = LocalDateTime.now();
				int duration = (int) Duration.between(att.getLoginTime(), logout).toMinutes();
				int timeLimit = 120;
				if (duration < timeLimit) {
					att.setAttendanceStatus(ABESNT);
				} else {
					att.setAttendanceStatus(PRESENT);
				}
				att.setLogoutTime(logout.toLocalTime());
				att.setTotalDurationMinutes(duration);
				attRepo.save(att);

				return ResponseEntity.ok(Utility.success("Attendance Ended Successfully"));
			}

			return ResponseEntity.badRequest().body(Utility.fail("Please Start The Attendance First"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting logoutTime: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> getLogInOutDetails(Integer empNumber) {
		try {
			if (empNumber == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(EMPNOTFOUND));
			}
			LocalDate today = LocalDate.now();

			EmpAttendance attendance = attRepo.findByEmpNumberAndDate(empNumber, today);
			if (attendance == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}

			AppEntity app = appRepo.findByEmpNumber(empNumber);

			if (app == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}

			LoginLogoutDto liloDto = new LoginLogoutDto();
			liloDto.setDate(attendance.getDate());
			liloDto.setEmpNumber(empNumber);
			liloDto.setEmpName(app.getUserName());
			liloDto.setLoginTime(attendance.getLoginTime());
			Duration duration = Duration.between(attendance.getLoginTime(), LocalTime.now());
			Long hour = duration.toHours();
			Long min = duration.toMinutes() % 60;
			Integer h = attendance.getTotalDurationMinutes() != null ? attendance.getTotalDurationMinutes() / 60 : 0;
			Integer m = attendance.getTotalDurationMinutes() != null ? attendance.getTotalDurationMinutes() % 60 : 0;
			if(attendance.getLogoutTime() == null) {
				liloDto.setTimeSpent(String.format("%02d:%02d", hour, min));
			}else {
				liloDto.setTimeSpent(String.format("%02d:%02d", h, m));
			}
			
			return ResponseEntity.ok(Utility.success(liloDto));

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting getLogInOutDetails: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> getAttendance(Integer empNumber, LocalDate fromDate, LocalDate toDate) {

		try {

			if (empNumber == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(EMPNOTFOUND));
			}
			AppEntity app = appRepo.findByEmpNumber(empNumber);
			if (app == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(EMPNOTFOUND));
			}

			List<EmpAttendance> attList = attRepo.findByEmpNumberFromToDates(empNumber, fromDate, toDate);
			if (attList == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}

			List<AttendanceDto> dtoList = attList.stream().map(att -> {
				AttendanceDto dto = new AttendanceDto();
				dto.setEmpNumber(empNumber);
				dto.setEmpName(app.getUserName());
				dto.setDate(att.getDate());
				dto.setLoginTime(att.getLoginTime());
				dto.setLogoutTime(att.getLogoutTime());
				dto.setTotalDuration(att.getTotalDurationMinutes());
				dto.setAttendanceStatus(att.getAttendanceStatus());
				return dto;
			}).toList();
			return ResponseEntity.ok(Utility.success(dtoList));

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting getAttendance: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> raiseRegularization(RegularizationReqDto dto) {

		try {
			if (dto == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}

			UserDetailsEntity userDet = userRepo.findByEmpNumber(dto.getEmpNumber());
			if (userDet == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(EMPNOTFOUND));
			}

			EmpAttendance att = attRepo.findByEmpNumberAndDate(dto.getEmpNumber(), dto.getAttendanceDate());

			if (att == null) {
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility
						.fail("You had not started attendance at mentioned date, Please recheck the date applied!!"));
			} else {

				AttendanceRegularizationRequest atReq = arrRepo.findByEmpNumberAndDate(dto.getEmpNumber(),
						dto.getAttendanceDate());

				if (atReq != null) {
					if (atReq.getEmpNumber() != null && atReq.getAttendanceDate() != null
							&& dto.getEmpNumber().equals(atReq.getEmpNumber())
							&& dto.getAttendanceDate().equals(atReq.getAttendanceDate())) {

						return ResponseEntity.ok(Utility.success("Request Already Raised"));
					}
				} else {

					AttendanceRegularizationRequest newReq = new AttendanceRegularizationRequest();
					newReq.setEmpNumber(dto.getEmpNumber());
					newReq.setUserName(userDet.getDisplayName());
					newReq.setManagerEmpNumber(userDet.getManagerECode());
					newReq.setManagerName(userDet.getManagerName());
					newReq.setAttendanceDate(dto.getAttendanceDate());
					newReq.setReason(dto.getReason());
					newReq.setApprovalStatus(PENDING);
					newReq.setRequestedOn(LocalDate.now());
					newReq.setStatus("1");
					newReq.setCreatedOn(LocalDateTime.now());
					arrRepo.save(newReq);
				}
			}

			return ResponseEntity.ok(Utility.success("Attendance Regularization Request submitted successfully"));

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while raising Regularization: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> approveRegularization(RegularizationApproveDto dto) {

		try {
			if (dto == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}
			UserDetailsEntity userDet = userRepo.findByEmpNumber(dto.getManagerEmpNumber());
			if (userDet == null) {
				log.info("Manager not found");
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail("Manager not found"));
			}

			AttendanceRegularizationRequest atReq = arrRepo.findByEmpNumberAndStatus(dto.getEmpNumber(), PENDING);
			if (atReq == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}

			atReq.setApprovedBy(userDet.getDisplayName());
			atReq.setManagerRemark(dto.getManagerRemark());
			atReq.setApprovalStatus(dto.getApprovalStatus());
			atReq.setDecisionDate(dto.getDecesionDate());
			arrRepo.save(atReq);

			EmpAttendance attendance = attRepo.findByEmpNumberAndDate(dto.getEmpNumber(), atReq.getAttendanceDate());
			if (attendance != null && atReq.getApprovalStatus().equals(APPROVED)) {
				attendance.setAttendanceStatus(PRESENT);
				attRepo.save(attendance);
			}

			return ResponseEntity.ok(Utility.success("Action Done Successfully"));
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting approveRegularization: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> getRegRequest(Integer managerempNumber) {

		try {

			if (managerempNumber == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail("Manager Not Found"));
			}
			List<AttendanceRegularizationRequest> attReqList = arrRepo.getByEmpNumberAndStatus(managerempNumber,
					PENDING);
			if (attReqList == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}
			List<RegRequestDto> dtoList = attReqList.stream().map(att -> {
				RegRequestDto dto = new RegRequestDto();
				dto.setId(att.getId());
				dto.setEmpNumber(att.getEmpNumber());
				dto.setEmpName(att.getUserName());
				dto.setManagerName(att.getManagerName());
				dto.setAttendanceDate(att.getAttendanceDate());
				dto.setReason(att.getReason());
				dto.setRequestedOn(att.getRequestedOn());
				dto.setApprovalStatus(att.getApprovalStatus());
				return dto;
			}).toList();
			return ResponseEntity.ok(Utility.success(dtoList));

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting getRegRequest: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> getApprovedReq(String approvedBy) {

		try {

			if (approvedBy == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail("Approver Not Found"));
			}

			List<String> statuses = Arrays.asList(APPROVED, REJECTED);
			List<AttendanceRegularizationRequest> attReqList = arrRepo.getByApprovedByAndStatus(approvedBy, statuses);
			if (attReqList == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}

			List<ApprovedRegDto> dtoList = attReqList.stream().map(att -> {
				ApprovedRegDto dto = new ApprovedRegDto();
				dto.setEmpNumber(att.getEmpNumber());
				dto.setUserName(att.getUserName());
				dto.setManagerEmpNumber(att.getManagerEmpNumber());
				dto.setManagerName(att.getManagerName());
				dto.setAttendanceDate(att.getAttendanceDate());
				dto.setReason(att.getReason());
				dto.setRequestedOn(att.getRequestedOn());
				dto.setApprovedBy(approvedBy);
				dto.setManagerRemark(att.getManagerRemark());
				dto.setDecisionDate(att.getDecisionDate().toLocalDate());
				dto.setApprovalStatus(att.getApprovalStatus());
				return dto;
			}).toList();

			return ResponseEntity.ok(Utility.success(dtoList));

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting getApprovedReq: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> checkApprovalStatus(Integer empNumber) {

		try {

			if (empNumber == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail("Approver Not Found"));
			}

			List<AttendanceRegularizationRequest> attReqList = arrRepo.findByEmpNumber(empNumber);
			if (attReqList == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}

			List<CheckApprovalStatusDto> dtoList = attReqList.stream().map(att -> {
				CheckApprovalStatusDto dto = new CheckApprovalStatusDto();
				dto.setEmpNumber(att.getEmpNumber());
				dto.setUserName(att.getUserName());
				dto.setManagerEmpNumber(att.getManagerEmpNumber());
				dto.setManagerName(att.getManagerName());
				dto.setAttendanceDate(att.getAttendanceDate());
				dto.setReason(att.getReason());
				dto.setRequestedOn(att.getRequestedOn());
				dto.setApproverComments(att.getManagerRemark());
				dto.setApprovedBy(att.getApprovedBy());
				dto.setApprovalStatus(att.getApprovalStatus());
				return dto;
			}).toList();

			return ResponseEntity.ok(Utility.success(dtoList));

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting checkApprovalStatus: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> getSeparatedData() {

		try {

			List<EmpResignationRequest> empResReqList = resRepo.findSeparatedData(APPROVED);
			if (empResReqList == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}

			List<SeparatedDto> dtoList = empResReqList.stream().map(emp -> {
				SeparatedDto dto = new SeparatedDto();
				dto.setEmpNumber(emp.getEmpNumber());
				dto.setDisplayName(emp.getDisplayName());
				dto.setResignationDate(emp.getResignationDate());
				dto.setLastWorkingDay(emp.getLastWorkingDay());
				dto.setComments(emp.getComments());
				dto.setSubmittedOn(emp.getSubmittedOn().toLocalDate());
				dto.setApprovedBy(emp.getApprovedBy());
				dto.setApprovedOn(emp.getApprovedOn().toLocalDate());
				dto.setApprovalComments(emp.getApprovalComments());
				return dto;
			}).toList();

			return ResponseEntity.ok(Utility.success(dtoList));

		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting SeparatedData: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> ResApprovedListList() {

		try {
			Map<String, Object> response = new HashMap<>();
			List<EmpResignationRequest> resReqList = resRepo.getAllApprovedData();

			if (resReqList != null) {
				List<ResignationListDto> resDtoList = resReqList.stream().map(resReq -> {
					ResignationListDto resDto = new ResignationListDto();

					resDto.setEmpNumber(resReq.getEmpNumber());
					resDto.setDisplayName(resReq.getDisplayName());
					resDto.setResignationDate(resReq.getResignationDate());
					resDto.setLwd(resReq.getLastWorkingDay());
					resDto.setComments(resReq.getComments());
					resDto.setRequestStatus(resReq.getRequestStatus());
					return resDto;
				}).toList();
				response = Utility.success(resDtoList);
				response.put("count", resDtoList.size());
			}

			return ResponseEntity.ok(response);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting ResApprovedListList: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> revokeResignation(Integer empNumber) {

		try {

			if (empNumber == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}

			EmpResignationRequest req = resRepo.findByEmpNumber(empNumber);
			if (req == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}

			req.setStatus("2");
			resRepo.save(req);
			return ResponseEntity.ok(Utility.success("Resignation Request Deleted Successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting revokeResignation: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> revokeLeave(Integer empNumber, LocalDate startDate, LocalDate endDate) {

		try {

			if (empNumber == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}

			EmpLeaveRequest req = empReqRepo.findByEmpNumberSandEDates(empNumber, startDate, endDate);
			if (req == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}

			req.setStatus("2");
			empReqRepo.save(req);
			return ResponseEntity.ok(Utility.success("Leave Request Revoked Successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting revokeResignation: " + e.getMessage()));
		}
	}

}
