package com.micro.main.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.Data;

@Data
@Entity
@Table(name = "userdetails")
public class UserDetailsEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;
	
	@Column(name = "emp_code")
	private Integer empCode;
	
	@Column(name = "emp_number")
	private Integer empNumber;
	
	@Column(name = "profile_image")
	private byte[] profileImage;
	
	@Column(name = "display_name")
	private String displayName;
	
	@Column(name = "first_name")
	private String firstName;
	
	@Column(name = "last_name")
	private String lastName;
	
	@Column(name = "manager_empcode")
	private Integer managerECode;
	
	@Column(name = "manager_name")
	private String managerName;
	
	@Column(name = "manager_assigned_by")
	private Integer managerAssignedBy;
	
	@Column(name = "skills")
	private String skills;
	
	@Column(name = "city")
	private String city;
	
	@Column(name = "country")
	private String country;
	
	@Column(name = "pincode")
	private String pincode;
	
	@Column(name = "gender")
	private String gender;
	
	@Column(name = "blood_group")
	private String bloodGroup;
	
	@Column(name = "experience")
	private Double experience;
	
	@Column(name = "salary")
	private Double salary;
	
	@Column(name = "father_name")
	private String fatherName;
	
	@Column(name = "mother_name")
	private String motherName;
	
	@Column(name = "contact_number")
	private Long contactNumber;
	
	@Column(name = "email")
	private String email;
	
	@Column(name = "date_of_birth")
	@Temporal(TemporalType.DATE)
	private LocalDate dateOfBirth;
	
	@Column(name = "status")
	private String status;
	
	@Column(name = "created_on")
	private LocalDate createdOn;

}
