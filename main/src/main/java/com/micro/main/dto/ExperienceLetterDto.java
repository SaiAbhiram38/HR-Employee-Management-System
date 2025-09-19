package com.micro.main.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class ExperienceLetterDto {
	
	private String userFullName;
	private Integer empNumebr;
	private String designation;
	private LocalDate doj;
	private LocalDate lwd;
	private String firstName;
	private String lastName;
	private String gender;

}
