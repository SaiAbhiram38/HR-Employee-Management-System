package com.micro.main.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.micro.main.entity.Announcements;

public interface AnnouncementsRepository extends JpaRepository<Announcements, Integer> {

	@Query("SELECT A FROM Announcements A WHERE A.status = '1' AND A.visibleFrom <= :now AND (A.visibleUntil IS NULL OR A.visibleUntil >= :now)")
	List<Announcements> findVisibleAnnouncements(LocalDateTime now);

	@Query("SELECT A FROM Announcements A WHERE A.status = '1' ")
	List<Announcements> getAllData();

	@Query("SELECT A FROM Announcements A WHERE A.id =:id and A.status = '1' ")
	Announcements findAnnById(Integer id);

}
