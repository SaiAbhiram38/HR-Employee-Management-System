package com.micro.main.dto;

import java.time.LocalDate;

import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class UserPdfDto {
	
	private Integer empCode;
	private Integer empNumber;
	private MultipartFile profileImage;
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
	private Double expectedSalary;
	private Double providedSalary;
	private String fatherName;
	private String motherName;
	private Long contactNumber;
	private String email;
	private LocalDate dateOfBirth;
	private String designation;
	private String role;
	private LocalDate doj;
	private String docType;
	private String docName;


}
