package com.micro.proasset.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "emp_projects")
public class EmpProjects {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "project_id")
	private Integer projectId;
	
	@Column(name = "project_name")
	private String projectName;
	
	@Column(name = "description")
	private String description;
	
	@Column(name = "pm_id")
	private Integer pmId;
	
	@Column(name = "pm_name")
	private String pmName;
	
	@Column(name = "sm_id")
	private Integer smId;
	
	@Column(name = "sm_name")
	private String smName;
	
	@Column(name = "start_date")
	private LocalDate startDate;
	
	@Column(name = "expected_end_date")
	private LocalDate expectedEndDate;
	
	@Column(name = "actual_end_date")
	private LocalDate actualEndDate;
	
	@Column(name = "project_status")
	private String projectStatus;
	
	@Column(name = "status")
	private String status;
	
	@Column(name = "created_on")
	private LocalDateTime createdOn;

}
