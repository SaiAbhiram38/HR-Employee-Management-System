package com.micro.proasset.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class AllTeammetsDto {
	
	private Integer projectId;
	private String projectName;
	private String description;
	private Integer empNumber;
	private String empName;
	private LocalDate startDate;
	private LocalDate expectedEndDate;

}
