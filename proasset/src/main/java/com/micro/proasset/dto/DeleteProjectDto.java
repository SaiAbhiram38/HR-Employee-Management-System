package com.micro.proasset.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class DeleteProjectDto {
	
	private Integer id;
	private String projectName;
	private String pmName;
	private String smName;
	private LocalDate startDate;
	private LocalDate expectedEndDate;

}
