package com.micro.proasset.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class MyProjectDto {
	
	private Integer empNumber;
	private String empName;
	private Integer projectId;
	private String projectName;
	private String description;
	private Integer pmId;
	private Integer smId;
	private String pmName;
	private String smName;
	private LocalDate startDate;
	private LocalDate expectedEndDate;
	private LocalDate actualEndDate;
	private String projectStatus;

}
