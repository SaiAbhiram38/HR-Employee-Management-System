package com.micro.org.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class LeaveApprovedDto {
	
	private Integer empNumber;
	private String displayName;
	private String leaveType;
	private LocalDate startDate;
	private LocalDate endDate;
	private String dayPeriod;
	private String userComments;
	private String approvalComments;
	private LocalDate approvedOn;
	private String approvalStatus;

}
