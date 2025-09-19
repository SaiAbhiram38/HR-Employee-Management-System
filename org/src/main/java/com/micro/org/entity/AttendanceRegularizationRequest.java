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
@Table(name = "attendance_regularization_request")
public class AttendanceRegularizationRequest {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;
	
	@Column(name = "emp_number")
	private Integer empNumber;
	
	@Column(name = "user_name")
	private String userName;
	
	@Column(name = "manager_emp_number")
	private Integer managerEmpNumber;
	
	@Column(name = "manager_name")
	private String managerName;
	
	@Column(name = "attendance_date")
	private LocalDate attendanceDate;
	
	@Column(name = "reason")
	private String reason;
	
	@Column(name = "requested_on")
	private LocalDate requestedOn;
	
	@Column(name = "approved_by")
	private String approvedBy;
	
	@Column(name = "approval_status")
	private String approvalStatus;
	
	@Column(name = "status")
	private String status;
	
	@Column(name = "manager_remark")
	private String managerRemark;
	
	@Column(name = "decision_date")
	private LocalDateTime decisionDate;
	
	@Column(name = "created_on")
	private LocalDateTime createdOn;

}
