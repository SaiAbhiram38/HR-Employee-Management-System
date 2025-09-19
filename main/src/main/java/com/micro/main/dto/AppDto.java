package com.micro.main.dto;


import lombok.Data;

@Data
public class AppDto {

	private Integer empCode;
	private Integer empNumber;
	private String userName;
	private String email;
	private String password;
	private String designation;
	private String role;
	private Double salaryExpected;

}
