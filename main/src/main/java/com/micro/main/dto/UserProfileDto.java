package com.micro.main.dto;

import org.springframework.web.multipart.MultipartFile;

import lombok.Data;

@Data
public class UserProfileDto {
	
	private Integer empNumber;
	private MultipartFile profileImage;

}
