package com.micro.proasset.serviceimpl;

import java.security.Principal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.micro.proasset.common.Utility;
import com.micro.proasset.dto.ApproveAssetReqDto;
import com.micro.proasset.dto.AssetRequestDto;
import com.micro.proasset.dto.AssetRequestListDto;
import com.micro.proasset.dto.GetAllAssetRequestsDto;
import com.micro.proasset.entity.AppEntity;
import com.micro.proasset.entity.AssetRequest;
import com.micro.proasset.repository.AppRepository;
import com.micro.proasset.repository.AssetRequestRepository;
import com.micro.proasset.service.AssetService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class AssetServiceImpl implements AssetService {

	@Autowired
	AssetRequestRepository assRepo;

	@Autowired
	AppRepository appRepo;

	private static final String NOTFOUND = "No data found";
	private static final String PENDING = "PENDING";
	private static final String APPROVED = "APPROVED";
	private static final String REJECTED = "REJECTED";

	@Override
	public ResponseEntity<Map<String, Object>> assetRequest(AssetRequestDto data) {

		try {

			AssetRequest request = null;

			if (data == null) {
				return ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}

			AssetRequest req = assRepo.getByRequestDateAndEmpNumber(data.getEmpNumber(), LocalDate.now(),
					data.getItemName(), PENDING);

			if (req != null) {
				req.setItemName(data.getItemName());
				req.setDescription(data.getDescription());
				req.setPriority(data.getPriority());
				req.setRequestStatus(PENDING);
				req.setUpdatedBy(data.getEmpNumber());
				req.setUpdatedAt(LocalDateTime.now());
				assRepo.save(req);
				return ResponseEntity.ok(Utility.success("Request Updated Successfully"));

			}
			request = new AssetRequest();
			request.setEmpNumber(data.getEmpNumber());
			request.setRequestType(data.getRequestType());
			request.setItemName(data.getItemName());
			request.setDescription(data.getDescription());
			request.setPriority(data.getPriority());
			request.setRequestStatus(PENDING);
			request.setRequestDate(LocalDate.now());
			request.setCreatedBy(data.getEmpNumber());
			request.setCreatedAt(LocalDateTime.now());
			request.setStatus("1");

			assRepo.save(request);
			return ResponseEntity.ok(Utility.success("Request Submitted Successfully"));

		} catch (Exception e) {
			log.error("Exception during assetRequest", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception during assetRequest: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> getAllAssets(Integer empNumber) {

		try {

			if (empNumber == null) {
				ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}

			List<AssetRequest> reqList = assRepo.getByEmpnumber(empNumber);

			if (reqList == null) {
				ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}

			List<AssetRequestListDto> dtoList = reqList.stream().map(req -> {
				AssetRequestListDto dto = new AssetRequestListDto();
				dto.setEmpNumber(empNumber);
				dto.setRequestType(req.getRequestType());
				dto.setItemName(req.getItemName());
				dto.setDescription(req.getDescription());
				dto.setPriority(req.getPriority());
				dto.setRequestedDate(req.getRequestDate());
				dto.setAdminRemark(req.getAdminRemark());
				dto.setResolvedDate(req.getResolvedDate());
				dto.setRequestStatus(req.getRequestStatus());
				return dto;
			}).toList();

			return ResponseEntity.ok(Utility.success(dtoList));

		} catch (Exception e) {
			log.error("Exception during getAllAssets", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception during getAllAssets: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> deleteAssetRequest(Integer empNumber, LocalDate requestedDate,
			String itemName) {

		try {

			if (empNumber == null && requestedDate == null && itemName == null) {
				ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}

			AssetRequest request = assRepo.findByRequestDateAndEmpNumber(empNumber, requestedDate, itemName);

			if (request == null) {
				ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}

			request.setStatus("2");
			assRepo.save(request);
			return ResponseEntity.ok(Utility.success("Request Deleted Successfully"));

		} catch (Exception e) {
			log.error("Exception during deleteAssetRequest", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception during deleteAssetRequest: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> approveAssetRequest(Integer empNumber, LocalDate requestedDate,
			String itemName, ApproveAssetReqDto dto, Principal principal) {

		try {

			if (empNumber == null && requestedDate == null && itemName == null) {
				ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}
			AssetRequest request = assRepo.findByRequestDateAndEmpNumber(empNumber, requestedDate, itemName);
			if (request.getAdminRemark() != null && request.getResolvedDate() != null) {
				ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}
			
			request.setAdminRemark(dto.getAdminRemark());
	        request.setResolvedDate(LocalDate.now());
	        request.setRequestStatus(dto.getRequestStatus()); 
	        request.setUpdatedAt(LocalDateTime.now());

	        Integer loggedInEmpNumber = Integer.valueOf(principal.getName()); 
	        request.setUpdatedBy(loggedInEmpNumber);

			assRepo.save(request);

			return ResponseEntity.ok(Utility.success("Request " + dto.getRequestStatus() + " successfully"));

		} catch (Exception e) {
			log.error("Exception during approveAssetRequest", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception during approveAssetRequest: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> assetRequestsForApprovals() {

		try {

			List<AssetRequest> reqList = assRepo.getAllPendingStatusData(PENDING);
			if (reqList == null) {
				ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}

			List<GetAllAssetRequestsDto> dtoList = reqList.stream().map(req -> {
				GetAllAssetRequestsDto dto = new GetAllAssetRequestsDto();
				AppEntity app = appRepo.findByEmpNumber(req.getEmpNumber());
				dto.setEmpNumber(req.getEmpNumber());
				dto.setEmpName(app.getUserName());
				dto.setRequestType(req.getRequestType());
				dto.setItemName(req.getItemName());
				dto.setDescription(req.getDescription());
				dto.setPriority(req.getPriority());
				dto.setRequestedDate(req.getRequestDate());
				dto.setAdminRemark(req.getAdminRemark());
				dto.setResolvedDate(req.getResolvedDate());
				dto.setCreatedBy(req.getCreatedBy());
				dto.setRequestStatus(req.getRequestStatus());
				return dto;
			}).toList();

			return ResponseEntity.ok(Utility.success(dtoList));

		} catch (Exception e) {
			log.error("Exception during assetRequestsForApprovals", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception during assetRequestsForApprovals: " + e.getMessage()));
		}

	}

	@Override
	public ResponseEntity<Map<String, Object>> getAllAssetRequests() {
		
		try {

			List<String> statuses = Arrays.asList(APPROVED, REJECTED);

			List<AssetRequest> reqList = assRepo.getAllStatusData(statuses);
			if (reqList == null) {
				ResponseEntity.badRequest().body(Utility.fail(NOTFOUND));
			}

			List<GetAllAssetRequestsDto> dtoList = reqList.stream().map(req -> {
				GetAllAssetRequestsDto dto = new GetAllAssetRequestsDto();
				AppEntity app = appRepo.findByEmpNumber(req.getEmpNumber());
				dto.setEmpNumber(req.getEmpNumber());
				dto.setEmpName(app.getUserName());
				dto.setRequestType(req.getRequestType());
				dto.setItemName(req.getItemName());
				dto.setDescription(req.getDescription());
				dto.setPriority(req.getPriority());
				dto.setRequestedDate(req.getRequestDate());
				dto.setAdminRemark(req.getAdminRemark());
				dto.setResolvedDate(req.getResolvedDate());
				dto.setCreatedBy(req.getCreatedBy());
				dto.setRequestStatus(req.getRequestStatus());
				return dto;
			}).toList();

			return ResponseEntity.ok(Utility.success(dtoList));

		} catch (Exception e) {
			log.error("Exception during getAllAssetRequests", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(Utility.fail("Exception during getAllAssetRequests: " + e.getMessage()));
		}
	}

}
