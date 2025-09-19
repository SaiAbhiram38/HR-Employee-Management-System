package com.micro.main.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.micro.main.entity.EmpResignationRequest;


public interface EmpResignationRequestRepository extends JpaRepository<EmpResignationRequest, Integer> {

	@Query("SELECT A from EmpResignationRequest A where A.empNumber =:empNumber and A.status = '1'")
	EmpResignationRequest findByEmpNumber(Integer empNumber);

	@Query("SELECT A from EmpResignationRequest A where A.empNumber =:empNumber and A.requestStatus =:requestStatus and A.status = '1'")
	EmpResignationRequest findByEmpNumberAndReqStatus(Integer empNumber, String requestStatus);

	@Query("SELECT A from EmpResignationRequest A where A.status = '1' and A.requestStatus = 'PENDING' ")
	List<EmpResignationRequest> getAllData();

	@Query("SELECT A from EmpResignationRequest A where A.empNumber =:empNumber and A.status = '1'")
	List<EmpResignationRequest> getByEmpNumber(Integer empNumber);

	@Query("SELECT A from EmpResignationRequest A where A.status = '1' and A.requestStatus = 'APPROVED' and A.lastWorkingDay <= :today")
	List<EmpResignationRequest> getLwdData(LocalDate today);

	@Query("SELECT A from EmpResignationRequest A where A.empNumber =:empNumber and A.status = '1' and A.lastWorkingDay <= :today and A.requestStatus = 'APPROVED'")
	EmpResignationRequest findByEmpNumberandLWD(Integer empNumber, LocalDate today);

	@Query("""
			    SELECT e FROM EmpResignationRequest e
			    WHERE e.requestStatus = :requestStatus
			      AND e.status = '2'
			      AND e.submittedOn = (
			          SELECT MAX(er.submittedOn)
			          FROM EmpResignationRequest er
			          WHERE er.empNumber = e.empNumber
			            AND er.requestStatus = :requestStatus
			            AND er.status = '2'
			      )
			""")
	List<EmpResignationRequest> findSeparatedData(String requestStatus);
	
	@Query("SELECT A from EmpResignationRequest A where A.status = '1' and A.requestStatus = 'APPROVED' ")
	List<EmpResignationRequest> getAllApprovedData();
	
	@Query("SELECT A from EmpResignationRequest A where A.empNumber =:empNumber and A.status = '1' and A.requestStatus = 'PENDING'")
	EmpResignationRequest findByEmpNumberandPenStatus(Integer empNumber);

}
