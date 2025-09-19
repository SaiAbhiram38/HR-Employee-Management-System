package com.micro.org.dto;

import lombok.Data;

@Data
public class ApproveRequestDto {
	
	private Integer id;
	private Integer managerEmpNumber;
	private String approvalComments;
	private Integer approvedBy;
	private String approvalStatus;

}
