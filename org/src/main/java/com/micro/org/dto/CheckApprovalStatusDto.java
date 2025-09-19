package com.micro.org.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class CheckApprovalStatusDto {
	
	private Integer empNumber;
	private String userName;
	private Integer managerEmpNumber;
	private String managerName;
	private LocalDate attendanceDate;
	private String reason;
	private LocalDate requestedOn;
	private String approverComments;
	private String approvedBy;
	private String approvalStatus;

}
