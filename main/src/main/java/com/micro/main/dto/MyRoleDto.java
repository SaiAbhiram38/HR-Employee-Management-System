package com.micro.main.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class MyRoleDto {
	
	private Integer empCode;
	private Integer empNumber;
	private String userName;
	private String email;
	private String designation;
	private String role;
	private Double salary;
	private LocalDate doj;

}
