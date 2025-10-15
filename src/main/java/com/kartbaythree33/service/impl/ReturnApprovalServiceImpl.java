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
import com.kartbaythree33.dao.ReturnApprovalDAO;
import com.kartbaythree33.domain.ReturnApproval;
import com.kartbaythree33.dto.ReturnApprovalDTO;
import com.kartbaythree33.dto.ReturnApprovalSearchDTO;
import com.kartbaythree33.dto.ReturnApprovalPageDTO;
import com.kartbaythree33.dto.ReturnApprovalConvertCriteriaDTO;
import com.kartbaythree33.dto.common.RequestDTO;
import com.kartbaythree33.dto.common.ResultDTO;
import com.kartbaythree33.service.ReturnApprovalService;
import com.kartbaythree33.util.ControllerUtils;


@Service
public class ReturnApprovalServiceImpl extends GenericServiceImpl<ReturnApproval, Integer> implements ReturnApprovalService {

    private final static Logger logger = LoggerFactory.getLogger(ReturnApprovalServiceImpl.class);

	@Autowired
	ReturnApprovalDAO returnApprovalDao;

	

	@Override
	public GenericDAO<ReturnApproval, Integer> getDAO() {
		return (GenericDAO<ReturnApproval, Integer>) returnApprovalDao;
	}
	
	public List<ReturnApproval> findAll () {
		List<ReturnApproval> returnApprovals = returnApprovalDao.findAll();
		
		return returnApprovals;	
		
	}

	public ResultDTO addReturnApproval(ReturnApprovalDTO returnApprovalDTO, RequestDTO requestDTO) {

		ReturnApproval returnApproval = new ReturnApproval();

		returnApproval.setReturnApprovalId(returnApprovalDTO.getReturnApprovalId());

		returnApproval.setApprovalStatus(returnApprovalDTO.getApprovalStatus());

		returnApproval.setApprovalDate(returnApprovalDTO.getApprovalDate());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		returnApproval = returnApprovalDao.save(returnApproval);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<ReturnApproval> getAllReturnApprovals(Pageable pageable) {
		return returnApprovalDao.findAll(pageable);
	}

	public Page<ReturnApproval> getAllReturnApprovals(Specification<ReturnApproval> spec, Pageable pageable) {
		return returnApprovalDao.findAll(spec, pageable);
	}

	public ResponseEntity<ReturnApprovalPageDTO> getReturnApprovals(ReturnApprovalSearchDTO returnApprovalSearchDTO) {
	
			Integer returnApprovalId = returnApprovalSearchDTO.getReturnApprovalId(); 
 			String approvalStatus = returnApprovalSearchDTO.getApprovalStatus(); 
 			Date approvalDate = returnApprovalSearchDTO.getApprovalDate();
 			String sortBy = returnApprovalSearchDTO.getSortBy();
			String sortOrder = returnApprovalSearchDTO.getSortOrder();
			String searchQuery = returnApprovalSearchDTO.getSearchQuery();
			Integer page = returnApprovalSearchDTO.getPage();
			Integer size = returnApprovalSearchDTO.getSize();

	        Specification<ReturnApproval> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, returnApprovalId, "returnApprovalId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, approvalStatus, "approvalStatus"); 
			
			spec = ControllerUtils.andIfNecessary(spec, approvalDate, "approvalDate");
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("approvalStatus")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<ReturnApproval> returnApprovals = this.getAllReturnApprovals(spec, pageable);
		
		//System.out.println(String.valueOf(returnApprovals.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(returnApprovals.getTotalPages()));
		
		List<ReturnApproval> returnApprovalsList = returnApprovals.getContent();
		
		ReturnApprovalConvertCriteriaDTO convertCriteria = new ReturnApprovalConvertCriteriaDTO();
		List<ReturnApprovalDTO> returnApprovalDTOs = this.convertReturnApprovalsToReturnApprovalDTOs(returnApprovalsList,convertCriteria);
		
		ReturnApprovalPageDTO returnApprovalPageDTO = new ReturnApprovalPageDTO();
		returnApprovalPageDTO.setReturnApprovals(returnApprovalDTOs);
		returnApprovalPageDTO.setTotalElements(returnApprovals.getTotalElements());
		return ResponseEntity.ok(returnApprovalPageDTO);
	}

	public List<ReturnApprovalDTO> convertReturnApprovalsToReturnApprovalDTOs(List<ReturnApproval> returnApprovals, ReturnApprovalConvertCriteriaDTO convertCriteria) {
		
		List<ReturnApprovalDTO> returnApprovalDTOs = new ArrayList<ReturnApprovalDTO>();
		
		for (ReturnApproval returnApproval : returnApprovals) {
			returnApprovalDTOs.add(convertReturnApprovalToReturnApprovalDTO(returnApproval,convertCriteria));
		}
		
		return returnApprovalDTOs;

	}
	
	public ReturnApprovalDTO convertReturnApprovalToReturnApprovalDTO(ReturnApproval returnApproval, ReturnApprovalConvertCriteriaDTO convertCriteria) {
		
		ReturnApprovalDTO returnApprovalDTO = new ReturnApprovalDTO();

		returnApprovalDTO.setReturnApprovalId(returnApproval.getReturnApprovalId());

		returnApprovalDTO.setApprovalStatus(returnApproval.getApprovalStatus());

		returnApprovalDTO.setApprovalDate(returnApproval.getApprovalDate());
		
		return returnApprovalDTO;
	}

	public ResultDTO updateReturnApproval(ReturnApprovalDTO returnApprovalDTO, RequestDTO requestDTO) {
		
		ReturnApproval returnApproval = returnApprovalDao.getById(returnApprovalDTO.getReturnApprovalId());
		
		returnApproval.setReturnApprovalId(ControllerUtils.setValue(returnApproval.getReturnApprovalId(), returnApprovalDTO.getReturnApprovalId()));
		
		returnApproval.setApprovalStatus(ControllerUtils.setValue(returnApproval.getApprovalStatus(), returnApprovalDTO.getApprovalStatus()));
		
		returnApproval.setApprovalDate(ControllerUtils.setValue(returnApproval.getApprovalDate(), returnApprovalDTO.getApprovalDate()));

        returnApproval = returnApprovalDao.save(returnApproval);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ReturnApprovalDTO getReturnApprovalDTOById(Integer returnApprovalId) {
	
		ReturnApproval returnApproval = returnApprovalDao.getById(returnApprovalId);
		
		ReturnApprovalConvertCriteriaDTO convertCriteria = new ReturnApprovalConvertCriteriaDTO();
		return(this.convertReturnApprovalToReturnApprovalDTO(returnApproval,convertCriteria));
	}

}
