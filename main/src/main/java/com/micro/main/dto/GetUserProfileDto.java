package com.micro.main.dto;

import lombok.Data;

@Data
public class GetUserProfileDto {
	
	private Integer empNumber;
	private String firstName;
	private String lastName;
	private String email;
	private String managerName;

}
