package com.micro.org.serviceimpl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.micro.org.common.Utility;
import com.micro.org.dto.CreateTrainingDto;
import com.micro.org.dto.ManagerTreeDto;
import com.micro.org.dto.NoManagerCountDto;
import com.micro.org.dto.OrganizationDto;
import com.micro.org.dto.RegisteredDataListDto;
import com.micro.org.dto.TeamMemberDto;
import com.micro.org.dto.TrainingStatusDto;
import com.micro.org.dto.TrainingsDto;
import com.micro.org.entity.AppEntity;
import com.micro.org.entity.RegisterTrainings;
import com.micro.org.entity.TrainingCalander;
import com.micro.org.entity.UserDetailsEntity;
import com.micro.org.repository.AppRepository;
import com.micro.org.repository.EmpLeaveRequestRepository;
import com.micro.org.repository.RegisterTrainingsRepository;
import com.micro.org.repository.TrainingCalanderRepository;
import com.micro.org.repository.UserDetailsRepository;
import com.micro.org.service.OrganizationService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OrganizationServiceImpl implements OrganizationService {

	@Autowired
	AppRepository appRepo;

	@Autowired
	UserDetailsRepository userRepo;

	@Autowired
	EmpLeaveRequestRepository empReqRepo;

	@Autowired
	TrainingCalanderRepository trainRepo;
	
	@Autowired
	RegisterTrainingsRepository regRepo;

	private static final String NOTFOUND = "No data found";
	private static final String YETTOSTART = "Yet To Start";
	private static final String INPROGRESS = "In Progress";
	private static final String COMPLETED = "Completed";

	@Override
	public ResponseEntity<Map<String, Object>> getOrganizationData() {

		try {

			List<AppEntity> appList = appRepo.findAllData();
			if (appList == null) {
				log.info(NOTFOUND);
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}

			List<OrganizationDto> dtoList = appList.stream().map(app -> {
				OrganizationDto dto = new OrganizationDto();
				dto.setEmpCode(app.getEmpCode());
				dto.setEmpNumber(app.getEmpNumber());
				dto.setUserName(app.getUserName());
				dto.setDesignation(app.getDesignation());
				dto.setRole(app.getRole());
				return dto;
			}).toList(); // .collect(Collectors.toList()); used toList in the place of commented code

			return ResponseEntity.ok(Utility.success(dtoList));

		} catch (Exception e) {

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("exception while getting organization data: " + e));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> assignManager(Integer userEmpNumber, Integer managerEmpNumber,
			Integer managerAssignedBy) {

		try {

			if (userEmpNumber == null && managerEmpNumber == null) {
				log.info("Data is incomplete");
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail("Data is incomplete"));
			}

			UserDetailsEntity user = userRepo.findByEmpNumber(userEmpNumber);
			if (user == null) {
				log.info("user data not found");
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail("user data not found"));
			}

			AppEntity manager = appRepo.findByEmpNumber(managerEmpNumber);
			if (manager == null) {
				log.info("manager data not Found");
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail("manager data not found"));
			}

			if (user.getManagerECode() != null && user.getManagerName() != null) {

				if (user.getEmpNumber().equals(userEmpNumber) && user.getManagerECode().equals(managerEmpNumber)) {

					log.info("employee has already existing manager");
					return ResponseEntity.status(HttpStatus.NOT_FOUND)
							.body(Utility.fail("employee has already existing manager"));
				}
			}

			user.setManagerECode(manager.getEmpNumber());
			user.setManagerName(manager.getUserName());
			user.setManagerAssignedBy(managerAssignedBy);
			userRepo.save(user);
			return ResponseEntity.ok(Utility.success("Manager Assigned Successfully"));

		} catch (Exception e) {

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("exception while assigning manager: " + e));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> managerTree(Integer empNumber) {
		try {
			if (empNumber == null) {
				return ResponseEntity.badRequest().body(Utility.fail("Employee Number is missing."));
			}

			List<UserDetailsEntity> result = new ArrayList<>();
			Set<Integer> visited = new HashSet<>(); // Track visited employee numbers

			buildHierarchy(empNumber, result, visited);

			List<ManagerTreeDto> simplifiedResults = result.stream().map(e -> new ManagerTreeDto(e.getEmpNumber(),
					e.getDisplayName(), e.getProfileImage(), e.getManagerECode())).toList();
//	            .collect(Collectors.toList());    used toList in the place of commented code

			return ResponseEntity.ok(Utility.success(simplifiedResults));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while fetching manager tree: " + e.getMessage()));
		}
	}

	private void buildHierarchy(Integer empNumber, List<UserDetailsEntity> result, Set<Integer> visited) {
		if (empNumber == null || visited.contains(empNumber))
			return;

		visited.add(empNumber);

		List<UserDetailsEntity> directReports = userRepo.getByEmpNumber(empNumber);

		if (directReports != null) {
			for (UserDetailsEntity subordinate : directReports) {
				if (subordinate != null) {
					result.add(subordinate);
					buildHierarchy(subordinate.getEmpNumber(), result, visited);
				}
			}
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> getNoManagerCount() {

		try {

			List<UserDetailsEntity> userList = userRepo.getNoManagerCount();
			if (userList == null) {
				log.info(NOTFOUND);
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Utility.fail(NOTFOUND));
			}

			List<NoManagerCountDto> managerList = userList.stream().map(user -> {
				NoManagerCountDto manager = new NoManagerCountDto();
				manager.setEmpCode(user.getEmpCode());
				manager.setEmpNumber(user.getEmpNumber());
				manager.setDisplayName(user.getDisplayName());
				manager.setGender(user.getGender());
				manager.setExperience(user.getExperience());
				manager.setSalary(user.getSalary());
				return manager;
			}).toList(); // .collect(Collectors.toList()); used toList in the place of commented code

			Map<String, Object> response = Utility.success(managerList);
			response.put("count", managerList.size());
			return ResponseEntity.ok(response);

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while fetching no manager count: " + e.getMessage()));
		}
	}

	private void trainingDetails(TrainingCalander train, CreateTrainingDto dto) {
		train.setTrainerName(dto.getTrainerName());
		train.setLocation(dto.getLocation());
		train.setDepartment(dto.getDepartment());
		train.setDescription(dto.getDescription());
		train.setCreatedBy(dto.getCreatedBy());
	}

	@Override
	public ResponseEntity<Map<String, Object>> createTraining(CreateTrainingDto dto) {

		try {

			if (dto == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}
			TrainingCalander train = trainRepo.findByTitleAndDates(dto.getTitle(), dto.getVisibleFrom(),
					dto.getStartDate(), dto.getEndDate());
			if (train != null) {
				trainingDetails(train, dto);
				train.setUpdatedOn(LocalDateTime.now());
				trainRepo.save(train);
				return ResponseEntity.ok(Utility.success("Training Updated Successfully"));
			}

			train = new TrainingCalander();
			trainingDetails(train, dto);
			train.setTitle(dto.getTitle());
			train.setVisibleFrom(dto.getVisibleFrom());
			train.setStartDate(dto.getStartDate());
			train.setEndDate(dto.getEndDate());
			train.setStatus("1");
			train.setTrainingStatus(YETTOSTART);
			train.setCreatedOn(LocalDateTime.now());
			trainRepo.save(train);

			return ResponseEntity.ok(Utility.success("Training Created Successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting createTraining: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> createdTrainingsList() {

		try {

			List<TrainingCalander> trainList = trainRepo.getAllData();
			if (trainList == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}

			List<TrainingsDto> dtoList = trainList.stream().map(train -> {
				TrainingsDto dto = new TrainingsDto();
				dto.setTitle(train.getTitle());
				dto.setTrainerName(train.getTrainerName());
				dto.setVisibleFrom(train.getVisibleFrom());
				dto.setStartDate(train.getStartDate());
				dto.setEndDate(train.getEndDate());
				dto.setLocation(train.getLocation());
				dto.setDepartment(train.getDepartment());
				dto.setDescription(train.getDescription());
				dto.setTrainingStatus(train.getTrainingStatus());
				dto.setCreatedBy(train.getCreatedBy());
				dto.setCreatedOn(train.getCreatedOn().toLocalDate());
				return dto;
			}).toList();

			return ResponseEntity.ok(Utility.success(dtoList));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting createdTrainingsList: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> revokeTraining(String title, LocalDate visibleFrom, LocalDate startDate,
			LocalDate endDate) {

		try {

			if (title == null && visibleFrom == null && startDate == null && endDate == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}

			TrainingCalander train = trainRepo.findByTitleAndDates(title, visibleFrom, startDate, endDate);
			if (train == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}

			train.setStatus("2");
			trainRepo.save(train);
			return ResponseEntity.ok(Utility.success("Training deleted successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting revokeTraining: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> trainingStatusChange(TrainingStatusDto dto) {

		try {

			if (dto == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}

			TrainingCalander cal = trainRepo.findByTitleAndDates(dto.getTitle(), dto.getVisibleFrom(),
					dto.getStartDate(), dto.getEndDate());

			if (cal == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}

			if (dto.getTrainingStatus().equals(COMPLETED)) {
				cal.setTrainingStatus(dto.getTrainingStatus());
			}

			if (dto.getStartDate().isBefore(LocalDate.now()) && dto.getTrainingStatus().equals(INPROGRESS)) {
				cal.setTrainingStatus(dto.getTrainingStatus());
			}

			trainRepo.save(cal);
			return ResponseEntity.ok(Utility.success("Statuc Chnaged Successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting trainingStatusChange: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> trainingsList() {
		
		try {
			
			LocalDate now = LocalDate.now();

			List<TrainingCalander> trainList = trainRepo.findVisibleTrainings(now);
			if (trainList == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}

			List<TrainingsDto> dtoList = trainList.stream().map(train -> {
				TrainingsDto dto = new TrainingsDto();
				dto.setTitle(train.getTitle());
				dto.setTrainerName(train.getTrainerName());
				dto.setVisibleFrom(train.getVisibleFrom());
				dto.setStartDate(train.getStartDate());
				dto.setEndDate(train.getEndDate());
				dto.setLocation(train.getLocation());
				dto.setDepartment(train.getDepartment());
				dto.setDescription(train.getDescription());
				dto.setTrainingStatus(train.getTrainingStatus());
				dto.setCreatedBy(train.getCreatedBy());
				dto.setCreatedOn(train.getCreatedOn().toLocalDate());
				return dto;
			}).toList();

			return ResponseEntity.ok(Utility.success(dtoList));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting createdTrainingsList: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> registerTraining(String title, LocalDate startDate, LocalDate endDate, TeamMemberDto dto) {
		
		try {
			
			if (title == null && startDate == null && endDate == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}
			
			TrainingCalander train = trainRepo.findByDates(title, startDate, endDate);
			if(train == null) {
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Utility.fail(NOTFOUND));
			}
			
			RegisterTrainings regTrain = regRepo.findByIdEmpNumebr(train.getTrainingId(), dto.getEmpNumber());
			if(regTrain != null) {
				return ResponseEntity.status(HttpStatus.CONFLICT)
				        .body(Utility.success("Already registered for this training."));
			}
			
			regTrain = new RegisterTrainings();
			regTrain.setTrainingId(train.getTrainingId());
			regTrain.setEmpNumber(dto.getEmpNumber());
			regTrain.setEmpName(dto.getEmpName());
			regTrain.setCreatedOn(LocalDateTime.now());
			regTrain.setStatus("1");
			regRepo.save(regTrain);
			return ResponseEntity.ok(Utility.success("Registered Successfully"));
			
		}catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting registerTraining: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> viewRegisteredList(String title, LocalDate startDate, LocalDate endDate) {
		
		try {
			TrainingCalander train = trainRepo.findByDates(title, startDate, endDate);
			if(train == null) {
				return ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}
			
			List<RegisterTrainings> regTrainList = regRepo.getByTrainingId(train.getTrainingId());
			if(regTrainList == null) {
				return ResponseEntity.ok(Utility.success("No One Registered Still"));
			}
			
			List<RegisteredDataListDto> dtoList = regTrainList.stream().map(reg -> {
				RegisteredDataListDto dto = new RegisteredDataListDto();
				dto.setTrainingId(reg.getTrainingId());
				dto.setEmpNumber(reg.getEmpNumber());
				dto.setEmpName(reg.getEmpName());
				dto.setRegisteredOn(reg.getCreatedOn().toLocalDate());
				return dto;
			}).toList();
			
			return ResponseEntity.ok(Utility.success(dtoList));
			
		}catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception while getting viewRegisteredList: " + e.getMessage()));
		}

	}

}
