package com.micro.org.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class UserLeaveRequestDto {
	
	private Integer empCode;
	private Integer empNumber;
	private String displayName;
	private String leaveType;
	private LocalDate startDate;
	private LocalDate endDate;
	private String dayPeriod;
	private String userComments;

}
