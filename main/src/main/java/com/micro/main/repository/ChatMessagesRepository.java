package com.micro.main.repository;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.micro.main.entity.ChatMessages;

public interface ChatMessagesRepository extends JpaRepository<ChatMessages, Integer>{
	
	@Query("SELECT c FROM ChatMessages c WHERE " +
		       "((c.senderEmpNumber = :emp1 AND c.receiverEmpNumber = :emp2) OR " +
		       "(c.senderEmpNumber = :emp2 AND c.receiverEmpNumber = :emp1)) And " +
		       "c.status ='1'"+
		       "ORDER BY c.timestamp ASC")
		List<ChatMessages> getChatHistory(Integer emp1, Integer emp2);
	
	@Query("SELECT c FROM ChatMessages c WHERE (c.senderEmpNumber = :empNumber OR c.receiverEmpNumber = :empNumber) AND c.status = '1' ORDER BY c.timestamp DESC")
	List<ChatMessages> findRecentChats(Integer empNumber, PageRequest pageRequest);
	

}
