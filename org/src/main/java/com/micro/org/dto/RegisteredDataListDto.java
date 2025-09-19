package com.micro.org.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class RegisteredDataListDto {
	
	private Integer trainingId;
	private Integer empNumber;
	private String empName;
	private LocalDate registeredOn;

}
