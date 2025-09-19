package com.micro.org.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.micro.org.entity.EmpLeaveCalander;


public interface EmpLeaveCalanderRepository extends JpaRepository<EmpLeaveCalander, Integer> {
	
	@Query("SELECT A from EmpLeaveCalander A where A.status = '1'")
	List<EmpLeaveCalander> getAllData();

}
