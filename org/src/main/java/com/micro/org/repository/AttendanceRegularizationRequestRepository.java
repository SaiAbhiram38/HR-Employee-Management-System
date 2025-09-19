package com.micro.org.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.micro.org.entity.AttendanceRegularizationRequest;


public interface AttendanceRegularizationRequestRepository extends JpaRepository<AttendanceRegularizationRequest, Integer>{
	
	@Query("Select A from AttendanceRegularizationRequest A where A.empNumber =:empNumber and A.approvalStatus =:approvalStatus and A.status = '1'")
	AttendanceRegularizationRequest findByEmpNumberAndStatus(Integer empNumber, String approvalStatus);

	@Query("Select A from AttendanceRegularizationRequest A where A.empNumber =:empNumber and A.attendanceDate =:attendanceDate and A.status = '1'")
	AttendanceRegularizationRequest findByEmpNumberAndDate(Integer empNumber, LocalDate attendanceDate);

	@Query("Select A from AttendanceRegularizationRequest A where A.empNumber =:empNumber and A.status = '1'")
	List<AttendanceRegularizationRequest> findByEmpNumber(Integer empNumber);
	
	@Query("Select A from AttendanceRegularizationRequest A where A.managerEmpNumber =:managerEmpNumber and A.approvalStatus =:approvalStatus and A.status = '1'")
	List<AttendanceRegularizationRequest> getByEmpNumberAndStatus(Integer managerEmpNumber, String approvalStatus);
	
	@Query("Select A from AttendanceRegularizationRequest A where A.approvedBy =:approvedBy and A.approvalStatus IN :approvalStatus and A.status = '1'")
	List<AttendanceRegularizationRequest> getByApprovedByAndStatus(String approvedBy, List<String> approvalStatus);


}
