package com.kartbaythree33.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.kartbaythree33.dao.GenericDAO;
import com.kartbaythree33.service.GenericService;
import com.kartbaythree33.service.impl.GenericServiceImpl;
import com.kartbaythree33.dao.CategoryAssignmentDAO;
import com.kartbaythree33.domain.CategoryAssignment;
import com.kartbaythree33.dto.CategoryAssignmentDTO;
import com.kartbaythree33.dto.CategoryAssignmentSearchDTO;
import com.kartbaythree33.dto.CategoryAssignmentPageDTO;
import com.kartbaythree33.dto.CategoryAssignmentConvertCriteriaDTO;
import com.kartbaythree33.dto.common.RequestDTO;
import com.kartbaythree33.dto.common.ResultDTO;
import com.kartbaythree33.service.CategoryAssignmentService;
import com.kartbaythree33.util.ControllerUtils;


@Service
public class CategoryAssignmentServiceImpl extends GenericServiceImpl<CategoryAssignment, Integer> implements CategoryAssignmentService {

    private final static Logger logger = LoggerFactory.getLogger(CategoryAssignmentServiceImpl.class);

	@Autowired
	CategoryAssignmentDAO categoryAssignmentDao;

	

	@Override
	public GenericDAO<CategoryAssignment, Integer> getDAO() {
		return (GenericDAO<CategoryAssignment, Integer>) categoryAssignmentDao;
	}
	
	public List<CategoryAssignment> findAll () {
		List<CategoryAssignment> categoryAssignments = categoryAssignmentDao.findAll();
		
		return categoryAssignments;	
		
	}

	public ResultDTO addCategoryAssignment(CategoryAssignmentDTO categoryAssignmentDTO, RequestDTO requestDTO) {

		CategoryAssignment categoryAssignment = new CategoryAssignment();

		categoryAssignment.setCategoryAssignmentId(categoryAssignmentDTO.getCategoryAssignmentId());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		categoryAssignment = categoryAssignmentDao.save(categoryAssignment);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<CategoryAssignment> getAllCategoryAssignments(Pageable pageable) {
		return categoryAssignmentDao.findAll(pageable);
	}

	public Page<CategoryAssignment> getAllCategoryAssignments(Specification<CategoryAssignment> spec, Pageable pageable) {
		return categoryAssignmentDao.findAll(spec, pageable);
	}

	public ResponseEntity<CategoryAssignmentPageDTO> getCategoryAssignments(CategoryAssignmentSearchDTO categoryAssignmentSearchDTO) {
	
			Integer categoryAssignmentId = categoryAssignmentSearchDTO.getCategoryAssignmentId(); 
 			String sortBy = categoryAssignmentSearchDTO.getSortBy();
			String sortOrder = categoryAssignmentSearchDTO.getSortOrder();
			String searchQuery = categoryAssignmentSearchDTO.getSearchQuery();
			Integer page = categoryAssignmentSearchDTO.getPage();
			Integer size = categoryAssignmentSearchDTO.getSize();

	        Specification<CategoryAssignment> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, categoryAssignmentId, "categoryAssignmentId"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<CategoryAssignment> categoryAssignments = this.getAllCategoryAssignments(spec, pageable);
		
		//System.out.println(String.valueOf(categoryAssignments.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(categoryAssignments.getTotalPages()));
		
		List<CategoryAssignment> categoryAssignmentsList = categoryAssignments.getContent();
		
		CategoryAssignmentConvertCriteriaDTO convertCriteria = new CategoryAssignmentConvertCriteriaDTO();
		List<CategoryAssignmentDTO> categoryAssignmentDTOs = this.convertCategoryAssignmentsToCategoryAssignmentDTOs(categoryAssignmentsList,convertCriteria);
		
		CategoryAssignmentPageDTO categoryAssignmentPageDTO = new CategoryAssignmentPageDTO();
		categoryAssignmentPageDTO.setCategoryAssignments(categoryAssignmentDTOs);
		categoryAssignmentPageDTO.setTotalElements(categoryAssignments.getTotalElements());
		return ResponseEntity.ok(categoryAssignmentPageDTO);
	}

	public List<CategoryAssignmentDTO> convertCategoryAssignmentsToCategoryAssignmentDTOs(List<CategoryAssignment> categoryAssignments, CategoryAssignmentConvertCriteriaDTO convertCriteria) {
		
		List<CategoryAssignmentDTO> categoryAssignmentDTOs = new ArrayList<CategoryAssignmentDTO>();
		
		for (CategoryAssignment categoryAssignment : categoryAssignments) {
			categoryAssignmentDTOs.add(convertCategoryAssignmentToCategoryAssignmentDTO(categoryAssignment,convertCriteria));
		}
		
		return categoryAssignmentDTOs;

	}
	
	public CategoryAssignmentDTO convertCategoryAssignmentToCategoryAssignmentDTO(CategoryAssignment categoryAssignment, CategoryAssignmentConvertCriteriaDTO convertCriteria) {
		
		CategoryAssignmentDTO categoryAssignmentDTO = new CategoryAssignmentDTO();

		categoryAssignmentDTO.setCategoryAssignmentId(categoryAssignment.getCategoryAssignmentId());
		
		return categoryAssignmentDTO;
	}

	public ResultDTO updateCategoryAssignment(CategoryAssignmentDTO categoryAssignmentDTO, RequestDTO requestDTO) {
		
		CategoryAssignment categoryAssignment = categoryAssignmentDao.getById(categoryAssignmentDTO.getCategoryAssignmentId());
		
		categoryAssignment.setCategoryAssignmentId(ControllerUtils.setValue(categoryAssignment.getCategoryAssignmentId(), categoryAssignmentDTO.getCategoryAssignmentId()));

        categoryAssignment = categoryAssignmentDao.save(categoryAssignment);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public CategoryAssignmentDTO getCategoryAssignmentDTOById(Integer categoryAssignmentId) {
	
		CategoryAssignment categoryAssignment = categoryAssignmentDao.getById(categoryAssignmentId);
		
		CategoryAssignmentConvertCriteriaDTO convertCriteria = new CategoryAssignmentConvertCriteriaDTO();
		return(this.convertCategoryAssignmentToCategoryAssignmentDTO(categoryAssignment,convertCriteria));
	}

}
