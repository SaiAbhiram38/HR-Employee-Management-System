package com.micro.org.dto;


import java.time.LocalDate;

import lombok.Data;

@Data
public class UserResignationDataDto {
	
	private Integer empCode;
	private Integer empNumber;
	private String displayName;
	private LocalDate resignationDate;
	private String comments;
	private LocalDate submittedOn;
	private String approverName;
	private LocalDate lastWorkingDay;
	private String approvalComments;
	private LocalDate approvedOn;
	private String requestStatus;

}
