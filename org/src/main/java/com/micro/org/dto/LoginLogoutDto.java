package com.micro.org.dto;

import java.time.LocalDate;
import java.time.LocalTime;

import lombok.Data;

@Data
public class LoginLogoutDto {
	
	private Integer empNumber;
	private String empName;
	private LocalDate date;
	private LocalTime loginTime;
	private String timeSpent;


}
