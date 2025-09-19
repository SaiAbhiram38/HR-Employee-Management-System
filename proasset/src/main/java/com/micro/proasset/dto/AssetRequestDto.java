package com.micro.proasset.dto;

import lombok.Data;

@Data
public class AssetRequestDto {
	
	private Integer empNumber;
	private String requestType;
	private String itemName;
	private String description;
	private String priority;
	private Integer createdBy;

}
