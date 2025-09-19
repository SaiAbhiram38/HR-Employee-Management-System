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
@Table(name = "my_app")
public class AppEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;
	
	@Column(name = "emp_code")
	private Integer empCode;
	
	@Column(name = "emp_number")
	private Integer empNumber;
	
	@Column(name = "user_name")
	private String userName;
	
	@Column(name = "email")
	private String email;
	
	@Column(name = "password")
	private String password;
	
	@Column(name = "designation")
	private String designation;
	
	@Column(name = "role")
	private String role;
	
	@Column(name = "salary_expected")
	private Double salaryExpected;
	
	@Column(name = "doj")
	private LocalDateTime doj;
	
	@Column(name = "status")
	private String status;

}
