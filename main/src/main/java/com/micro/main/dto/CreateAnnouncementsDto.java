package com.micro.main.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class CreateAnnouncementsDto {
	
	private String title;
	private String message;
	private String postedBy;
	private LocalDateTime visibleFrom;
	private LocalDateTime visibleUntil;
	private Integer createdBy;

}
