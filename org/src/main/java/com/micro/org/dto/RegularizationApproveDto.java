package com.micro.org.dto;

import java.time.LocalDateTime;

import lombok.Data;

@Data
public class RegularizationApproveDto {
	
	private Integer empNumber;
	private Integer managerEmpNumber;
	private String approvalStatus;
	private String managerRemark;
	private LocalDateTime decesionDate;

}
