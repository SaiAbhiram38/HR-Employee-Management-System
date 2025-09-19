package com.micro.org.entity;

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
@Table(name = "emp_leave_calander")
public class EmpLeaveCalander {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;
	
	@Column(name = "leave_date")
	private String leaveDate;
	
	@Column(name = "leave_day")
	private String leaveDay;
	
	@Column(name = "leave_year")
	private Integer leaveYear;
	
	@Column(name = "leave_description")
	private String leaveDescription;
	
	@Column(name = "status")
	private String status;
	
	@Column(name = "created_on")
	private LocalDateTime createdOn;
}
