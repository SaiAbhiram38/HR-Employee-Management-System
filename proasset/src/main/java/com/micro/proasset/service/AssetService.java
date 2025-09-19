package com.micro.proasset.service;

import java.security.Principal;
import java.time.LocalDate;
import java.util.Map;

import org.springframework.http.ResponseEntity;

import com.micro.proasset.dto.ApproveAssetReqDto;
import com.micro.proasset.dto.AssetRequestDto;



public interface AssetService {

	ResponseEntity<Map<String, Object>> assetRequest(AssetRequestDto data);

	ResponseEntity<Map<String, Object>> getAllAssets(Integer empNumber);

	ResponseEntity<Map<String, Object>> deleteAssetRequest(Integer empNumber, LocalDate requestedDate, String itemName);

	ResponseEntity<Map<String, Object>> approveAssetRequest(Integer empNumber, LocalDate requestedDate,
			String itemName, ApproveAssetReqDto dto, Principal principal);

	ResponseEntity<Map<String, Object>> assetRequestsForApprovals();

	ResponseEntity<Map<String, Object>> getAllAssetRequests();

}
