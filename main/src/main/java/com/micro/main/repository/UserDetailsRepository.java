package com.micro.main.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.micro.main.entity.UserDetailsEntity;

public interface UserDetailsRepository extends JpaRepository<UserDetailsEntity, Integer>{
	
	@Query("select A from UserDetailsEntity A where A.empCode = :empCode and A.status = '1'")
	UserDetailsEntity findByEmpCode(Integer empCode);
	
	@Query("select A from UserDetailsEntity A where A.managerECode = :empCode and A.status = '1'")
	List<UserDetailsEntity> getByEmpCode(Integer empCode);
	
	@Query("select A from UserDetailsEntity A where A.status = '1' and A.managerECode is null")
	List<UserDetailsEntity> getNoManagerCount();

	@Query("select A from UserDetailsEntity A where A.empNumber = :empNumber and A.status = '1'")
	UserDetailsEntity findByEmpNumber(Integer empNumber);
	
	@Query("select A from UserDetailsEntity A where A.managerECode = :empNumber and A.status = '1'")
	List<UserDetailsEntity> getByEmpNumber(Integer empNumber);

	@Query("select A from UserDetailsEntity A where A.status = '1' and A.salary is null and A.empNumber is not null")
	List<UserDetailsEntity> findNoSalaryData();
	
	@Query(value = "SELECT A FROM UserDetailsEntity A WHERE MONTH(A.dateOfBirth) = :month AND DAY(A.dateOfBirth) = :day AND A.status ='1'")
	List<UserDetailsEntity> findTodaysBirthdays(Integer month, Integer day);

}
