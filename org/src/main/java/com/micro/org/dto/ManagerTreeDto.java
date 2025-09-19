package com.micro.org.dto;


import lombok.Data;

@Data
public class ManagerTreeDto {
	
	private Integer empNumber;
	private String empName;
	private byte[] profileImage;
	private Integer managerECode;
	public ManagerTreeDto(Integer empNumber, String empName, byte[] profileImage, Integer managerECode) {
		super();
		this.empNumber = empNumber;
		this.empName = empName;
		this.profileImage = profileImage;
		this.managerECode = managerECode;
	}
	

}
