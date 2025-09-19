package com.micro.main.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.Data;

@Data
public class GetMessagesDto {
	
	private Integer sender;
	private Integer receiver;
	private String receiverName;
	private String message;
	private LocalDate date;
	private LocalTime time;

}
