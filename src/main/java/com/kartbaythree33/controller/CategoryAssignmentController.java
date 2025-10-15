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

import com.kartbaythree33.domain.CategoryAssignment;
import com.kartbaythree33.dto.CategoryAssignmentDTO;
import com.kartbaythree33.dto.CategoryAssignmentSearchDTO;
import com.kartbaythree33.dto.CategoryAssignmentPageDTO;
import com.kartbaythree33.service.CategoryAssignmentService;
import com.kartbaythree33.dto.common.RequestDTO;
import com.kartbaythree33.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/categoryAssignment")
@RestController
public class CategoryAssignmentController {

	private final static Logger logger = LoggerFactory.getLogger(CategoryAssignmentController.class);

	@Autowired
	CategoryAssignmentService categoryAssignmentService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<CategoryAssignment> getAll() {

		List<CategoryAssignment> categoryAssignments = categoryAssignmentService.findAll();
		
		return categoryAssignments;	
	}

	@GetMapping(value = "/{categoryAssignmentId}")
	@ResponseBody
	public CategoryAssignmentDTO getCategoryAssignment(@PathVariable Integer categoryAssignmentId) {
		
		return (categoryAssignmentService.getCategoryAssignmentDTOById(categoryAssignmentId));
	}

 	@RequestMapping(value = "/addCategoryAssignment", method = RequestMethod.POST)
	public ResponseEntity<?> addCategoryAssignment(@RequestBody CategoryAssignmentDTO categoryAssignmentDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = categoryAssignmentService.addCategoryAssignment(categoryAssignmentDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/categoryAssignments")
	public ResponseEntity<CategoryAssignmentPageDTO> getCategoryAssignments(CategoryAssignmentSearchDTO categoryAssignmentSearchDTO) {
 
		return categoryAssignmentService.getCategoryAssignments(categoryAssignmentSearchDTO);
	}	

	@RequestMapping(value = "/updateCategoryAssignment", method = RequestMethod.POST)
	public ResponseEntity<?> updateCategoryAssignment(@RequestBody CategoryAssignmentDTO categoryAssignmentDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = categoryAssignmentService.updateCategoryAssignment(categoryAssignmentDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}
