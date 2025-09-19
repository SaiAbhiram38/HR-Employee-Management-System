package com.micro.org.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class LeaveRequestDto {
	
	private Integer id;
	private Integer empCode;
	private Integer empNumber;
	private String displayName;
	private Integer managerEmpNumber;
	private String leaveType;
	private LocalDate startDate;
	private LocalDate endDate;
	private String dayPeriod;
	private String userComments;
	private Integer approvedBy;
	private String approvalComments;
	private String approvalStatus;

}
