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

@Entity
@Data
@Table(name = "training_calander")
public class TrainingCalander {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "training_id")
	private Integer trainingId;
	
	@Column(name = "title")
	private String title;
	
	@Column(name = "trainer_name")
	private String trainerName;
	
	@Column(name = "visible_from")
	private LocalDate visibleFrom;
	
	@Column(name = "start_date")
	private LocalDate startDate;
	
	@Column(name = "end_date")
	private LocalDate endDate;
	
	@Column(name = "training_status")
	private String trainingStatus;
	
	@Column(name = "location")
	private String location;
	
	@Column(name = "department")
	private String department;
	
	@Column(name = "description")
	private String description;
	
	@Column(name = "status")
	private String status;
	
	@Column(name = "created_on")
	private LocalDateTime createdOn;
	
	@Column(name = "updated_on")
	private LocalDateTime updatedOn;
	
	@Column(name = "created_by")
	private Integer createdBy;
	
}
