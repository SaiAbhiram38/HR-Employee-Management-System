package com.micro.org.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class SeparatedDto {
	
	private Integer empNumber;
	private String displayName;
	private LocalDate resignationDate;
	private LocalDate lastWorkingDay;
	private String comments;
	private LocalDate submittedOn;
	private Integer approvedBy;
	private String approvalComments;
	private LocalDate approvedOn;

}
