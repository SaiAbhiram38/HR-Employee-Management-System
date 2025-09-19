package com.micro.main.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.micro.main.entity.UserDocuments;

public interface JoiningDocumentsRepository extends JpaRepository<UserDocuments, Integer>{
	
	@Query("select A from UserDocuments A where A.empCode = :empCode and A.documentType = :documentType and A.status = '1'")
	UserDocuments findByEmpCodeAndDocType(Integer empCode, String documentType);

	@Query("select A from UserDocuments A where A.empCode = :empCode and A.status = '1'")
	List<UserDocuments> findByEmpCode(Integer empCode);

}
