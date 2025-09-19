package com.micro.main.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "user_documents")
public class UserDocuments {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Integer id;
	
	@Column(name = "emp_code")
	private Integer empCode;
	
	@Column(name = "display_name")
	private String displayName;
	
	@Column(name = "document_type")
	private String documentType;
	
	@Column(name = "document_name")
	private String documentName;
	
	@Column(name = "document_location")
	private String documentLocation;
	
	@Column(name = "status")
	private String status;
	
	@Column(name = "created_on")
	private LocalDate createdOn;
	
	@Column(name = "modified_on")
	private LocalDate modifiedOn;

}
