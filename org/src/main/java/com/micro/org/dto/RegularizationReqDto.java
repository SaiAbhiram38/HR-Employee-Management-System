package com.micro.org.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class RegularizationReqDto {
	
	private Integer empNumber;
	private LocalDate attendanceDate;
	private String reason;
	

}
