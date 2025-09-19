package com.micro.main.dto;

import lombok.Data;

@Data
public class UpdatePasswordDto {
	
	private Integer empNumber;
	private String oldPassword;
	private String newPassword;

}
