package com.micro.main.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

@Data
public class GetAllAnnouncementsDto {
	
	private Integer id;
	private String title;
	private String message;
	private String postedBy;
	private LocalDateTime visibleFrom;
	private LocalDateTime visibleUntil;
	private Integer createdBy;
	private LocalDate createdAt;

}
