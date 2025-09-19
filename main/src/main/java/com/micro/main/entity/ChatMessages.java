package com.micro.main.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "chat_messages")
public class ChatMessages {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;
	
	@Column(name = "sender_emp_number")
	private Integer senderEmpNumber;
	
	@Column(name = "receiver_emp_number")
	private Integer receiverEmpNumber;
	
	@Column(name = "message")
	private String message;
	
	@Column(name = "timestamp")
	private LocalDateTime timestamp;
	
	@Column(name = "status")
	private String status;

}
