package com.micro.org.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class ApproveResignationDto {
	
	private Integer empNumber;
	private LocalDate lastWorkingDay;
	private String requestStatus;
	private Integer approvedBy;
	private String approvalComments;

}
