package com.micro.org.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class ApplyResignationDto {
	
	private Integer empNumber;
	private String displayName;
	private LocalDate resignationDate;
	private String comments;

}
