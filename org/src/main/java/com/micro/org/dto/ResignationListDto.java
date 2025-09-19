package com.micro.org.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class ResignationListDto {
	
	private Integer empNumber;
	private String displayName;
	private LocalDate resignationDate;
	private LocalDate lwd;
	private String comments;
	private String requestStatus;

}
