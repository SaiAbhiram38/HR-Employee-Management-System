package com.micro.org.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class TrainingStatusDto {
	
	private String title;
	private LocalDate visibleFrom;
	private LocalDate startDate;
	private LocalDate endDate;
	private String trainingStatus;

}
