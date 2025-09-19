package com.micro.main.dto;

import lombok.Data;

@Data
public class SendMessageDto {
	
	private Integer sender;
	private Integer receiver;
	private String message;

}
