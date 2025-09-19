package com.micro.org.dto;

import lombok.Data;

@Data
public class NoManagerCountDto {
	
	private Integer empCode;
	private Integer empNumber;
	private String displayName;
	private String gender;
	private Double experience;
	private Double salary;

}
