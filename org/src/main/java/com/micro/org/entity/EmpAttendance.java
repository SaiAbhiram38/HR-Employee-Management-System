package com.micro.org.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "emp_attendance")
public class EmpAttendance {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;
	
	@Column(name = "emp_number")
	private Integer empNumber;
	
	@Column(name = "date")
	private LocalDate date;
	
	@Column(name = "login_time")
	private LocalTime loginTime;
	
	@Column(name = "logout_time")
	private LocalTime logoutTime;
	
	@Column(name = "total_duration_minutes")
	private Integer totalDurationMinutes;
	
	@Column(name = "attendance_status")
	private String attendanceStatus;
	
	@Column(name = "status")
	private String status;
	
	@Column(name = "created_on")
	private LocalDateTime createdOn;

}
