package com.micro.org.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.micro.org.entity.TrainingCalander;

public interface TrainingCalanderRepository extends JpaRepository<TrainingCalander, Integer> {

	@Query("Select A from TrainingCalander A where A.title =:title AND A.visibleFrom =:visibleFrom AND A.startDate =:startDate AND A.endDate =:endDate AND A.status ='1'")
	TrainingCalander findByTitleAndDates(String title, LocalDate visibleFrom, LocalDate startDate, LocalDate endDate);

	@Query("SELECT A FROM TrainingCalander A WHERE A.status = '1' ORDER BY A.startDate ASC")
	List<TrainingCalander> getAllData();
	
	@Query("Select A from TrainingCalander A where A.title =:title AND A.startDate =:startDate AND A.endDate =:endDate AND A.status ='1'")
	TrainingCalander findByDates(String title, LocalDate startDate, LocalDate endDate);
	
	@Query("SELECT A FROM TrainingCalander A WHERE A.visibleFrom <= :now AND A.startDate >= :now AND A.status = '1'")
	List<TrainingCalander> findVisibleTrainings(LocalDate now);
	
}
