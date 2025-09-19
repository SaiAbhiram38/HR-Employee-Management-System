package com.micro.main.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class BirthdayDto {
	
	private Integer empNumber;
	private String empName;
	private LocalDate dob;

}
