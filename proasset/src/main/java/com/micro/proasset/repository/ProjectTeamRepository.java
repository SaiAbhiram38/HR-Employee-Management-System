package com.micro.proasset.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.micro.proasset.entity.ProjectTeam;


public interface ProjectTeamRepository extends JpaRepository<ProjectTeam, Integer> {

	@Query("SELECT COUNT(p) FROM ProjectTeam p WHERE p.projectId = :projectId and p.status = '1'")
	Integer countByProjectId(Integer projectId);
	
	@Query("SELECT P FROM ProjectTeam P WHERE P.projectId = :projectId and P.status = '1'")
	List<ProjectTeam> findByProjectId(Integer projectId);
	
	@Query("SELECT p FROM ProjectTeam p WHERE p.projectId = :projectId AND p.empNumber = :empNumber AND p.status = '1'")
	List<ProjectTeam> getByProjectIdAndEmpNumber(Integer projectId, Integer empNumber);
	
	@Query("SELECT p FROM ProjectTeam p WHERE p.empNumber = :empNumber AND p.status = '1'")
	ProjectTeam findByEmpNumber(Integer empNumber);

	@Query("SELECT p FROM ProjectTeam p WHERE p.projectId = :projectId AND p.empNumber = :empNumber AND p.status = '1'")
	Boolean existsByProjectIdAndEmpNumber(Integer projectId, Integer empNumber);
	
	@Query("SELECT p FROM ProjectTeam p WHERE p.empNumber = :empNumber AND p.status = '1'")
	List<ProjectTeam> getByEmpNumber(Integer empNumber);

}
