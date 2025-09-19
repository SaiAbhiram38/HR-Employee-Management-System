package com.micro.proasset.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class CreateProjectDto {
	
	private String projectName;
	private String description;
	private Integer pmId;
	private Integer smId;
	private LocalDate startDate;
	private LocalDate expectedEndDate;	

}
