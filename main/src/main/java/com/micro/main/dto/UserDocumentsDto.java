package com.micro.main.dto;

import lombok.Data;

@Data
public class UserDocumentsDto {
	
	private Integer empCode;
	private String displayName;
	private String documentType;
	private String documentName;
	private String documentLocation;

}
