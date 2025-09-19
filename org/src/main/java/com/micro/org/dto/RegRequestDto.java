package com.micro.org.dto;

import java.time.LocalDate;
import lombok.Data;

@Data
public class RegRequestDto {
	
	private Integer id;
	private Integer empNumber;
	private String empName;
	private String managerName;
	private LocalDate attendanceDate;
	private String reason;
	private LocalDate requestedOn;
	private String approvalStatus;

}
