package com.micro.main.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class OfferLetterDto {
	
	private String userFullName;
	private Double salary;
	private String designation;
	private LocalDate doj;

}
