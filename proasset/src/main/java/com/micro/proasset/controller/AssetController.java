package com.micro.proasset.controller;

import java.security.Principal;
import java.time.LocalDate;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.micro.proasset.common.Utility;
import com.micro.proasset.dto.ApproveAssetReqDto;
import com.micro.proasset.dto.AssetRequestDto;
import com.micro.proasset.service.AssetService;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/app/asset")
@Slf4j
public class AssetController {
	
	@Autowired
	AssetService service;
	 	
	@PostMapping("/assetRequest")
	public ResponseEntity<Map<String, Object>> assetRequest(@RequestBody AssetRequestDto data) {

		log.info("assetRequest api called");
		try {
			return service.assetRequest(data);
		} catch (Exception e) {
			log.info("Error in assetRequest :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to assetRequest"));
		}

	}
	
	@GetMapping("/getAllAssets/{empNumber}")
	public ResponseEntity<Map<String, Object>> getAllAssets(@PathVariable Integer empNumber) {

		log.info("getAllAssets api called");
		try {
			return service.getAllAssets(empNumber);
		} catch (Exception e) {
			log.info("Error in getAllAssets :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to getAllAssets"));
		}

	}
	
	@PostMapping("/deleteAssetRequest/{empNumber}/{requestedDate}/{itemName}")
	public ResponseEntity<Map<String, Object>> deleteAssetRequest(@PathVariable Integer empNumber ,@PathVariable LocalDate requestedDate, @PathVariable String itemName) {

		log.info("deleteAssetRequest api called");
		try {
			return service.deleteAssetRequest(empNumber, requestedDate, itemName);
		} catch (Exception e) {
			log.info("Error in deleteAssetRequest :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to deleteAssetRequest"));
		}

	}
	
	@PostMapping("/approveAssetRequest/{empNumber}/{requestedDate}/{itemName}")
	public ResponseEntity<Map<String, Object>> approveAssetRequest(@PathVariable Integer empNumber ,@PathVariable LocalDate requestedDate, @PathVariable String itemName,
			@RequestBody ApproveAssetReqDto dto, Principal principal) {

		log.info("approveAssetRequest api called");
		try {
			return service.approveAssetRequest(empNumber, requestedDate, itemName, dto, principal);
		} catch (Exception e) {
			log.info("Error in approveAssetRequest :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to approveAssetRequest"));
		}

	}
	
	@GetMapping("/assetRequestsForApprovals")
	public ResponseEntity<Map<String, Object>> assetRequestsForApprovals() {

		log.info("assetRequestsForApprovals api called");
		try {
			return service.assetRequestsForApprovals();
		} catch (Exception e) {
			log.info("Error in assetRequestsForApprovals :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to assetRequestsForApprovals"));
		}

	}
	
	@GetMapping("/getAllAssetRequests")
	public ResponseEntity<Map<String, Object>> getAllAssetRequests() {

		log.info("getAllAssetRequests api called");
		try {
			return service.getAllAssetRequests();
		} catch (Exception e) {
			log.info("Error in getAllAssetRequests :" + e);
			return ResponseEntity.badRequest().body(Utility.fail("failed to getAllAssetRequests"));
		}

	}

}
