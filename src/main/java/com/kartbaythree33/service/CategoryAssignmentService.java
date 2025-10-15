package com.kartbaythree33.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbaythree33.domain.CategoryAssignment;
import com.kartbaythree33.dto.CategoryAssignmentDTO;
import com.kartbaythree33.dto.CategoryAssignmentSearchDTO;
import com.kartbaythree33.dto.CategoryAssignmentPageDTO;
import com.kartbaythree33.dto.CategoryAssignmentConvertCriteriaDTO;
import com.kartbaythree33.service.GenericService;
import com.kartbaythree33.dto.common.RequestDTO;
import com.kartbaythree33.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CategoryAssignmentService extends GenericService<CategoryAssignment, Integer> {

	List<CategoryAssignment> findAll();

	ResultDTO addCategoryAssignment(CategoryAssignmentDTO categoryAssignmentDTO, RequestDTO requestDTO);

	ResultDTO updateCategoryAssignment(CategoryAssignmentDTO categoryAssignmentDTO, RequestDTO requestDTO);

    Page<CategoryAssignment> getAllCategoryAssignments(Pageable pageable);

    Page<CategoryAssignment> getAllCategoryAssignments(Specification<CategoryAssignment> spec, Pageable pageable);

	ResponseEntity<CategoryAssignmentPageDTO> getCategoryAssignments(CategoryAssignmentSearchDTO categoryAssignmentSearchDTO);
	
	List<CategoryAssignmentDTO> convertCategoryAssignmentsToCategoryAssignmentDTOs(List<CategoryAssignment> categoryAssignments, CategoryAssignmentConvertCriteriaDTO convertCriteria);

	CategoryAssignmentDTO getCategoryAssignmentDTOById(Integer categoryAssignmentId);



	
}
