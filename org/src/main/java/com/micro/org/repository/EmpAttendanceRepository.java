package com.micro.org.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.micro.org.entity.EmpAttendance;


public interface EmpAttendanceRepository extends JpaRepository<EmpAttendance, Integer> {

	@Query("Select A from EmpAttendance A where A.empNumber =:empNumber and A.date =:today and A.status = '1'")
	EmpAttendance findByEmpNumberAndDate(Integer empNumber, LocalDate today);
	
	@Query("SELECT A FROM EmpAttendance A WHERE A.empNumber = :empNumber AND (A.date BETWEEN :fromDate AND :toDate) AND A.status = '1'")
	List<EmpAttendance> findByEmpNumberFromToDates(Integer empNumber, LocalDate fromDate, LocalDate toDate);

}
