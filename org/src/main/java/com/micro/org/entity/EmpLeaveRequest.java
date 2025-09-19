package com.micro.org.entity;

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
@Table(name = "emp_leave_request")
public class EmpLeaveRequest {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;
	
	@Column(name = "emp_code")
	private Integer empCode;
	
	@Column(name = "emp_number")
	private Integer empNumber;
	
	@Column(name = "display_name")
	private String displayName;
	
	@Column(name = "manager_emp_number")
	private Integer managerEmpNumber;
	
	@Column(name = "leave_type")
	private String leaveType;
	
	@Column(name = "start_date")
	private LocalDate startDate;
	
	@Column(name = "end_date")
	private LocalDate endDate;
	
	@Column(name = "day_period")
	private String dayPeriod;
	
	@Column(name = "user_comments")
	private String userComments;
	
	@Column(name = "created_on")
	private LocalDateTime createdOn;
	
	@Column(name = "approval_comments")
	private String approvalComments;
	
	@Column(name = "approved_by")
	private Integer approvedBy;
	
	@Column(name = "approval_status")
	private String approvalStatus;
	
	@Column(name = "approved_on")
	private LocalDateTime approvedOn;
	
	@Column(name = "status")
	private String status;

}
