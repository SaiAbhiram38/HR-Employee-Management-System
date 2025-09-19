package com.micro.proasset.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class GetAllAssetRequestsDto {
	
	private Integer empNumber;
	private String empName;
	private String requestType;
	private String itemName;
	private String description;
	private String priority;
	private LocalDate requestedDate;
	private String adminRemark;
	private LocalDate resolvedDate;
	private Integer createdBy;
	private String requestStatus;

}
