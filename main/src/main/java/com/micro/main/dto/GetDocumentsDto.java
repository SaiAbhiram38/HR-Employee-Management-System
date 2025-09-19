package com.micro.main.dto;

import lombok.Data;

@Data
public class GetDocumentsDto {
	
	private Integer empCode;
	private String displayName;
	private String documentType;
	private String documentName;
	private String documentLocation;
}
