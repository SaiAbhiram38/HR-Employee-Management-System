package com.micro.main.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class UserDetailsDto {
	
	private Integer empCode;
	private Integer empNumber;
	private String displayName;
	private String firstName;
	private String lastName;
	private Integer managerEmpCode;
	private String managerName;
	private String skills;
	private String city;
	private String country;
	private String pincode;
	private String gender;
	private String bloodGroup;
	private Double experience;
	private Double salary;
	private String fatherName;
	private String motherName;
	private Long contactNumber;
	private String email;
	private LocalDate dateOfBirth;


}
