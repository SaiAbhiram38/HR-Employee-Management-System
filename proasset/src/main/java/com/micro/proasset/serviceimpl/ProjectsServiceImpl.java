package com.micro.proasset.serviceimpl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.micro.proasset.common.Utility;
import com.micro.proasset.dto.AllTeammetsDto;
import com.micro.proasset.dto.AssignTeamDto;
import com.micro.proasset.dto.CreateProjectDto;
import com.micro.proasset.dto.CreatedProjectsListDto;
import com.micro.proasset.dto.DeleteProjectDto;
import com.micro.proasset.dto.DeleteTeamMetDto;
import com.micro.proasset.dto.MyProjectDto;
import com.micro.proasset.dto.StatusDto;
import com.micro.proasset.dto.TeamMemberDto;
import com.micro.proasset.entity.AppEntity;
import com.micro.proasset.entity.EmpProjects;
import com.micro.proasset.entity.ProjectTeam;
import com.micro.proasset.repository.AppRepository;
import com.micro.proasset.repository.EmpProjectsRepository;
import com.micro.proasset.repository.ProjectTeamRepository;
import com.micro.proasset.service.ProjectsService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ProjectsServiceImpl implements ProjectsService {

	@Autowired
	EmpProjectsRepository proRepo;

	@Autowired
	AppRepository appRepo;

	@Autowired
	ProjectTeamRepository proTeam;

	private static final String NOTFOUND = "No data found";
	private static final String PRONOTFOUND = "Project Not found";
	private static final String EMPNOTFOUND = "employee not found";
	private static final String YETTOSTART = "Yet To Start";
	private static final String INPROGRESS = "In Progress";
	private static final String COMPLETED = "Completed";


	@Override
	public ResponseEntity<Map<String, Object>> createProject(CreateProjectDto data) {

		try {
			EmpProjects project = null;

			if (data == null) {
				return ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}
			AppEntity app1 = appRepo.findByEmpNumber(data.getPmId());
			if (app1 == null) {
				return ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}
			AppEntity app2 = appRepo.findByEmpNumber(data.getSmId());
			if (app2 == null) {
				return ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}

			project = new EmpProjects();
			if(data.getExpectedEndDate().isBefore(data.getStartDate())) {
				return ResponseEntity.badRequest().body(Utility.fail("Error!!, Expected Date Cannot be before the start date"));
			}
			project.setProjectName(data.getProjectName());
			project.setDescription(data.getDescription());
			project.setPmId(data.getPmId());
			project.setPmName(app1.getUserName());
			project.setSmId(data.getSmId());
			project.setSmName(app2.getUserName());
			project.setStartDate(data.getStartDate());
			project.setExpectedEndDate(data.getExpectedEndDate());
			project.setProjectStatus(YETTOSTART);
			project.setStatus("1");
			project.setCreatedOn(LocalDateTime.now());

			proRepo.save(project);
			return ResponseEntity.ok(Utility.success("Project Created Successfully"));
			

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception during project creation: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> deleteProject(DeleteProjectDto data) {

		try {

			if (data == null) {
				return ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}

			EmpProjects project = proRepo.findByProjNameSandEDate(data.getProjectName(), data.getStartDate(),
					data.getExpectedEndDate());
			if (project != null) {
				project.setStatus("2");
				proRepo.save(project);

				List<ProjectTeam> teamList = proTeam.findByProjectId(project.getProjectId());
				if (teamList != null) {
					for (ProjectTeam team : teamList) {
						team.setStatus("2");
					}
					proTeam.saveAll(teamList);
				}
			}

			return ResponseEntity.ok(Utility.success("Selected Project deleted successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception during project deletion: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> getProjectsCreated() {

		try {
			List<EmpProjects> projectsList = proRepo.getCreatedProjects();
			if (projectsList == null) {
				return ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}

			List<CreatedProjectsListDto> dtoList = projectsList.stream().map(pro -> {
				CreatedProjectsListDto dto = new CreatedProjectsListDto();
				dto.setId(pro.getProjectId());
				dto.setProjectName(pro.getProjectName());
				dto.setPmName(pro.getPmName());
				dto.setSmName(pro.getSmName());
				dto.setStartDate(pro.getStartDate());
				dto.setExpectedEndDate(pro.getExpectedEndDate());
				dto.setActualEndDate(pro.getActualEndDate());
				dto.setProjectStatus(pro.getProjectStatus());
				Integer teamCount = proTeam.countByProjectId(pro.getProjectId());
				dto.setTeamCount(teamCount);
				return dto;
			}).toList();

			return ResponseEntity.ok(Utility.success(dtoList));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception during getting projects created: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> assignTeam(AssignTeamDto data) {
	    try {
	        EmpProjects project = proRepo.getById(data.getProjectId());
	        if (project == null) {
	            return ResponseEntity.badRequest().body(Utility.fail("Project not found."));
	        }

	        if (data.getTeam() == null || data.getTeam().isEmpty()) {
	            return ResponseEntity.badRequest().body(Utility.fail("No team members provided."));
	        }
	        List<Integer> alreadyAssigned = new ArrayList<>();

	        List<ProjectTeam> teamEntities = data.getTeam().stream()
	            .filter(member -> {
	                Boolean exists = proTeam.existsByProjectIdAndEmpNumber(data.getProjectId(), member.getEmpNumber());
	                if (Boolean.TRUE.equals(exists)) {
	                    alreadyAssigned.add(member.getEmpNumber());
	                    return false;
	                }
	                return true;
	            })
	            .map(member -> {
	                List<AppEntity> appList = appRepo.getByEmpNumber(member.getEmpNumber());
	                AppEntity app = (appList != null && !appList.isEmpty()) ? appList.get(0) : null;

	                ProjectTeam team = new ProjectTeam();
	                team.setProjectId(data.getProjectId());
	                team.setEmpNumber(member.getEmpNumber());
	                team.setEmpName(app != null ? app.getUserName() : "Unknown");
	                team.setAssignedOn(LocalDateTime.now());
	                team.setStatus("1");

	                return team;
	            })
	            .toList();

	        if (teamEntities.isEmpty()) {
	            return ResponseEntity.badRequest()
	                .body(Utility.fail("These employees are already assigned to this project: " + alreadyAssigned));
	        }

	        proTeam.saveAll(teamEntities);
	        return ResponseEntity.ok(Utility.success("Employees successfully assigned to the project."));

	    } catch (Exception e) {
	        e.printStackTrace();
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	            .body(Utility.fail("Exception during assigning Team: " + e.getMessage()));
	    }
	}

	@Override
	public ResponseEntity<Map<String, Object>> getAllEmpNumbers() {

		try {

			List<AppEntity> appList = appRepo.findAllData();
			if (appList == null) {
				return ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}

			List<TeamMemberDto> dtoList = appList.stream().map(app -> {
				TeamMemberDto dto = new TeamMemberDto();
				dto.setEmpNumber(app.getEmpNumber());
				dto.setEmpName(app.getUserName());
				return dto;
			}).toList();
			return ResponseEntity.ok(Utility.success(dtoList));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception during getting All EmpNumbers: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> getAllTeammets(Integer projectId) {

		try {
			List<ProjectTeam> teamList = proTeam.findByProjectId(projectId);
			if (teamList == null) {
				return ResponseEntity.badRequest().body(Utility.fail(PRONOTFOUND));
			}

			List<AllTeammetsDto> dtoList = teamList.stream().map(team -> {
				AllTeammetsDto dto = new AllTeammetsDto();
				dto.setProjectId(projectId);
				dto.setEmpNumber(team.getEmpNumber());
				dto.setEmpName(team.getEmpName());
				EmpProjects empProject = proRepo.getById(projectId);
				dto.setProjectName(empProject.getProjectName());
				dto.setDescription(empProject.getDescription());
				dto.setStartDate(empProject.getStartDate());
				dto.setExpectedEndDate(empProject.getExpectedEndDate());
				return dto;
			}).toList();

			return ResponseEntity.ok(Utility.success(dtoList));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception during getAllTeammets: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> deleteTeamMet(DeleteTeamMetDto data) {

		try {

			if (data == null) {
				return ResponseEntity.badRequest().body(Utility.fail(EMPNOTFOUND));
			}

			List<ProjectTeam> teamList = proTeam.getByProjectIdAndEmpNumber(data.getProjectId(), data.getEmpNumber());
			ProjectTeam team = teamList.stream().findFirst().orElse(null);
			if (team != null) {
				team.setStatus("2");
				proTeam.save(team);
			}

			return ResponseEntity.ok(Utility.success("Team Met Removed successfully"));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception during deleteTeamMet: " + e.getMessage()));
		}
	}

	@Override
	public ResponseEntity<Map<String, Object>> getMyProject(Integer empNumber) {

		try {
			List<MyProjectDto> dtoList = null;
			if (empNumber != null) {

				List<ProjectTeam> teamList = proTeam.getByEmpNumber(empNumber);
				
				if (teamList == null) {
					return ResponseEntity.badRequest().body(Utility.fail(EMPNOTFOUND));
				}
				dtoList = teamList.stream().map(team -> {
					MyProjectDto dto = new MyProjectDto();
					dto.setEmpNumber(empNumber);
					dto.setEmpName(team.getEmpName());
					dto.setProjectId(team.getProjectId());
					EmpProjects pro = proRepo.getById(team.getProjectId());
					if (pro != null) {
						dto.setProjectName(pro.getProjectName());
						dto.setDescription(pro.getDescription());
						dto.setPmId(pro.getPmId());
						dto.setPmName(pro.getPmName());
						dto.setSmId(pro.getSmId());
						dto.setSmName(pro.getSmName());
						dto.setStartDate(pro.getStartDate());
						dto.setExpectedEndDate(pro.getExpectedEndDate());
						dto.setActualEndDate(pro.getActualEndDate());
						dto.setProjectStatus(pro.getProjectStatus());
					
					}
					return dto;
				}).toList();
			}
			return ResponseEntity.ok(Utility.success(dtoList));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception during getMyProject: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> getAllUserEmpNumbers() {
		
		try {

			List<AppEntity> appList = appRepo.findAllUserData();
			if (appList == null) {
				return ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}

			List<TeamMemberDto> dtoList = appList.stream().map(app -> {
				TeamMemberDto dto = new TeamMemberDto();
				dto.setEmpNumber(app.getEmpNumber());
				dto.setEmpName(app.getUserName());
				return dto;
			}).toList();
			return ResponseEntity.ok(Utility.success(dtoList));

		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception during getting All EmpNumbers: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> statusChange(StatusDto dto) {
		
		try {
			
			EmpProjects project = proRepo.getById(dto.getProjectId());
	        if (project == null) {
	            return ResponseEntity.badRequest().body(Utility.fail("Project not found."));
	        }
	        
	        if(dto.getProjectStatus().equals(INPROGRESS) && project.getStartDate().isBefore(LocalDate.now())) {
		        project.setProjectStatus(dto.getProjectStatus());
		        project.setActualEndDate(null);
	        }
	        if(dto.getProjectStatus().equals(COMPLETED)) {
	        	project.setProjectStatus(dto.getProjectStatus());
	        	project.setActualEndDate(LocalDate.now());
	        }
	        proRepo.save(project);
	        return ResponseEntity.ok(Utility.success("Status Updated"));
			
		}catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception during getting statusChange: " + e.getMessage()));
		}
		
	}

}
