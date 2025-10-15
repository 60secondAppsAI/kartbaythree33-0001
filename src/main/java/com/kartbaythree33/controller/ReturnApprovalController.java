package com.kartbaythree33.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.kartbaythree33.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.kartbaythree33.domain.ReturnApproval;
import com.kartbaythree33.dto.ReturnApprovalDTO;
import com.kartbaythree33.dto.ReturnApprovalSearchDTO;
import com.kartbaythree33.dto.ReturnApprovalPageDTO;
import com.kartbaythree33.service.ReturnApprovalService;
import com.kartbaythree33.dto.common.RequestDTO;
import com.kartbaythree33.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/returnApproval")
@RestController
public class ReturnApprovalController {

	private final static Logger logger = LoggerFactory.getLogger(ReturnApprovalController.class);

	@Autowired
	ReturnApprovalService returnApprovalService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<ReturnApproval> getAll() {

		List<ReturnApproval> returnApprovals = returnApprovalService.findAll();
		
		return returnApprovals;	
	}

	@GetMapping(value = "/{returnApprovalId}")
	@ResponseBody
	public ReturnApprovalDTO getReturnApproval(@PathVariable Integer returnApprovalId) {
		
		return (returnApprovalService.getReturnApprovalDTOById(returnApprovalId));
	}

 	@RequestMapping(value = "/addReturnApproval", method = RequestMethod.POST)
	public ResponseEntity<?> addReturnApproval(@RequestBody ReturnApprovalDTO returnApprovalDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = returnApprovalService.addReturnApproval(returnApprovalDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/returnApprovals")
	public ResponseEntity<ReturnApprovalPageDTO> getReturnApprovals(ReturnApprovalSearchDTO returnApprovalSearchDTO) {
 
		return returnApprovalService.getReturnApprovals(returnApprovalSearchDTO);
	}	

	@RequestMapping(value = "/updateReturnApproval", method = RequestMethod.POST)
	public ResponseEntity<?> updateReturnApproval(@RequestBody ReturnApprovalDTO returnApprovalDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = returnApprovalService.updateReturnApproval(returnApprovalDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
