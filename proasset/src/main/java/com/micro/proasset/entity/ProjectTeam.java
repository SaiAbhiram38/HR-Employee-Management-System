package com.micro.proasset.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "project_team")
public class ProjectTeam {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "team_id")
	private Integer teamId;
	
	@Column(name = "project_id")
	private Integer projectId;
	
	@Column(name = "emp_number")
	private Integer empNumber;
	
	@Column(name = "emp_name")
	private String empName;
	
	@Column(name = "assigned_on")
	private LocalDateTime assignedOn;
	
	@Column(name = "status")
	private String status;

}
