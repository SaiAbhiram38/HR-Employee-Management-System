package com.micro.main.service;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Map;

import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import com.micro.main.dto.UserDocumentsDto;

public interface JoiningDocumentsService {

	ResponseEntity<Map<String, Object>> storeFile(MultipartFile file, UserDocumentsDto requestDto) throws IOException;
	
	ResponseEntity<Resource> loadDocument(Integer empCode, String documentType) throws FileNotFoundException;

	Map<String, Object> deleteDocument(Integer empCode, String documentType) throws FileNotFoundException;

	ResponseEntity<Map<String, Object>> getDocument(Integer empCode);

	byte[] getExcelData(Object object);

	byte[] generateResumePdf(Integer empNumber);

	byte[] generateOfferLetter(Integer empCode);

	byte[] generateExpLetter(Integer empNumber);




}
