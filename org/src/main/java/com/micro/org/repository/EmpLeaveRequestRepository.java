package com.micro.org.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.micro.org.entity.EmpLeaveRequest;

public interface EmpLeaveRequestRepository extends JpaRepository<EmpLeaveRequest, Integer>{

	@Query("SELECT A FROM EmpLeaveRequest A WHERE A.status = '1' AND A.approvalStatus = 'PENDING' AND A.managerEmpNumber = :managerEmpNumber")
	List<EmpLeaveRequest> getAllData(Integer managerEmpNumber);
	
	@Query("Select A from EmpLeaveRequest A where A.status = '1' and A.empNumber =:empNumber")
	List<EmpLeaveRequest> getByEmpNumber(Integer empNumber);
	
	@Query("SELECT A FROM EmpLeaveRequest A WHERE A.status = '1' AND (A.approvalStatus = 'APPROVED' OR A.approvalStatus = 'REJECTED') AND A.approvedBy = :approvedBy")
	List<EmpLeaveRequest> getApprovedData(Integer approvedBy);
	
	@Query("SELECT A FROM EmpLeaveRequest A WHERE A.status = '1' AND A.startDate =:startDate AND A.endDate =:endDate")
	EmpLeaveRequest compareSandEDates(LocalDate startDate, LocalDate endDate);
	
	@Query("SELECT A FROM EmpLeaveRequest A WHERE A.status = '1' AND A.empNumber =:empNumber AND A.startDate =:startDate AND A.endDate =:endDate")
	EmpLeaveRequest findByEmpNumberSandEDates(Integer empNumber, LocalDate startDate, LocalDate endDate);
	
}
