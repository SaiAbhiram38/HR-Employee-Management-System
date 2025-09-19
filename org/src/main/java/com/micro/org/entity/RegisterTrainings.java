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
@Table(name = "register_trainings")
public class RegisterTrainings {
	
	@Id
	@Column(name = "reg_id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer regId;
	
	@Column(name = "training_id")
	private Integer trainingId;
	
	@Column(name = "emp_number")
	private Integer empNumber;
	
	@Column(name = "emp_name")
	private String empName;
	
	@Column(name = "created_on")
	private LocalDateTime createdOn;
	
	@Column(name = "status")
	private String status;

}
