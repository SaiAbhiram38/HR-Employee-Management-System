package com.micro.proasset.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class AssetRequestListDto {
	
	private Integer empNumber;
	private String requestType;
	private String itemName;
	private String description;
	private String priority;
	private String requestStatus;
	private LocalDate requestedDate;
	private String adminRemark;
	private LocalDate resolvedDate;

}
