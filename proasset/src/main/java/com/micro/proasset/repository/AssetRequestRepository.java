package com.micro.proasset.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.micro.proasset.entity.AssetRequest;


public interface AssetRequestRepository extends JpaRepository<AssetRequest, Integer>{

	@Query("Select A from AssetRequest A where A.status = '1' and A.empNumber =:empNumber and A.requestDate =:requestDate and A.itemName =:itemName")
	AssetRequest findByRequestDateAndEmpNumber(Integer empNumber, LocalDate requestDate, String itemName);
	
	@Query("Select A from AssetRequest A where A.status = '1' and A.empNumber =:empNumber and A.requestDate =:requestDate and A.itemName =:itemName and A.requestStatus =:status")
	AssetRequest getByRequestDateAndEmpNumber(Integer empNumber, LocalDate requestDate, String itemName, String status);

	@Query("Select A from AssetRequest A where A.status = '1' and A.empNumber =:empNumber")
	List<AssetRequest> getByEmpnumber(Integer empNumber);
	
	@Query("Select A from AssetRequest A where A.status = '1' And A.requestStatus =:status")
	List<AssetRequest> getAllPendingStatusData(String status);
	
	@Query("Select A from AssetRequest A where A.status = '1' And A.requestStatus IN :statuses")
	List<AssetRequest> getAllStatusData(List<String> statuses);

}
