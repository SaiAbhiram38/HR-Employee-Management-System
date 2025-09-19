package com.micro.org.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.micro.org.entity.RegisterTrainings;

public interface RegisterTrainingsRepository extends JpaRepository<RegisterTrainings, Integer>{
	
	@Query("select A from RegisterTrainings A where A.trainingId =:trainingId AND A.empNumber =:empNumber AND A.status = '1'")
	RegisterTrainings findByIdEmpNumebr(Integer trainingId, Integer empNumber);
	
	@Query("select A from RegisterTrainings A where A.trainingId =:trainingId AND A.status = '1'")
	List<RegisterTrainings> getByTrainingId(Integer trainingId);

}
