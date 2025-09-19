package com.micro.proasset.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.micro.proasset.entity.AppEntity;


public interface AppRepository extends JpaRepository<AppEntity, Integer> {

	@Query("select A from AppEntity A where A.empCode = :empCode and A.status = '1'")
	AppEntity findByEmpCode(Integer empCode);
	
	@Query("select A from AppEntity A where A.empNumber = :empNumber and A.status = '1'")
	AppEntity findByEmpNumber(Integer empNumber);
	
	@Query("select A from AppEntity A where A.empNumber is not null and A.status = '1' and (A.role = \"ADMIN\" or A.role = \"USER\" or A.role = \"MANAGER\")")
	List<AppEntity> findAllData();
	
	@Query("select A from AppEntity A where A.status = '1' and A.role is null and A.empNumber is not null")
	List<AppEntity> findNoRoleData();
	
	@Query("select A from AppEntity A where A.status = '1' and A.empNumber is null")
	List<AppEntity> findNoEmpNumberData();

	@Query("SELECT MAX(a.empCode) FROM AppEntity a WHERE (a.role = 'USER' OR a.role IS NULL)")
	Integer findMaxEmpCodeForUserOrNullRole();
	
	@Query("SELECT MAX(a.empNumber) FROM AppEntity a")
	Integer findMaxEmpNumber();
	
	@Query("select A from AppEntity A where A.empNumber = :empNumber and A.status = '1'")
	List<AppEntity> getByEmpNumber(Integer empNumber);

	@Query("select A from AppEntity A where A.empNumber is not null and A.status = '1' and A.role = \"USER\"")
	List<AppEntity> findAllUserData();
}
