package com.micro.main.entity;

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
@Table(name = "emp_resignation_request")
public class EmpResignationRequest {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;
	
	@Column(name = "emp_number")
	private Integer empNumber;
	
	@Column(name = "display_name")
	private String displayName;
	
	@Column(name = "resignation_date")
	private LocalDate resignationDate;
	
	@Column(name = "last_working_day")
	private LocalDate lastWorkingDay;
	
	@Column(name = "comments")
	private String comments;
	
	@Column(name = "request_status")
	private String requestStatus;
	
	@Column(name = "submitted_on")
	private LocalDateTime submittedOn;
	
	@Column(name = "approved_by")
	private Integer approvedBy;
	
	@Column(name = "approval_comments")
	private String approvalComments;
	
	@Column(name = "approved_on")
	private LocalDateTime approvedOn;
	
	@Column(name = "status")
	private String status;

}
