package com.micro.proasset.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.micro.proasset.entity.EmpProjects;


public interface EmpProjectsRepository extends JpaRepository<EmpProjects, Integer>{
	
	@Query("Select A from EmpProjects A where A.projectName =:projectName and A.startDate =:startDate and A.expectedEndDate =:expectedEndDate and A.status = '1'")
	EmpProjects findByProjNameSandEDate(String projectName, LocalDate startDate, LocalDate expectedEndDate);
	
	@Query("select A from EmpProjects A where A.status = '1'")
	List<EmpProjects> getCreatedProjects();
	
	@Query("select A from EmpProjects A where A.status = '1' and A.projectId =:projectId")
	EmpProjects getById(Integer projectId);

}
