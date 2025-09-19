package com.micro.org.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class CreateTrainingDto {
	
	private String title;
	private String trainerName;
	private LocalDate visibleFrom;
	private LocalDate startDate;
	private LocalDate endDate;
	private String location;
	private String department;
	private String description;
	private Integer createdBy;

}
