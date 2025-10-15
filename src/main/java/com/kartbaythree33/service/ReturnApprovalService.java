package com.kartbaythree33.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbaythree33.domain.ReturnApproval;
import com.kartbaythree33.dto.ReturnApprovalDTO;
import com.kartbaythree33.dto.ReturnApprovalSearchDTO;
import com.kartbaythree33.dto.ReturnApprovalPageDTO;
import com.kartbaythree33.dto.ReturnApprovalConvertCriteriaDTO;
import com.kartbaythree33.service.GenericService;
import com.kartbaythree33.dto.common.RequestDTO;
import com.kartbaythree33.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ReturnApprovalService extends GenericService<ReturnApproval, Integer> {

	List<ReturnApproval> findAll();

	ResultDTO addReturnApproval(ReturnApprovalDTO returnApprovalDTO, RequestDTO requestDTO);

	ResultDTO updateReturnApproval(ReturnApprovalDTO returnApprovalDTO, RequestDTO requestDTO);

    Page<ReturnApproval> getAllReturnApprovals(Pageable pageable);

    Page<ReturnApproval> getAllReturnApprovals(Specification<ReturnApproval> spec, Pageable pageable);

	ResponseEntity<ReturnApprovalPageDTO> getReturnApprovals(ReturnApprovalSearchDTO returnApprovalSearchDTO);
	
	List<ReturnApprovalDTO> convertReturnApprovalsToReturnApprovalDTOs(List<ReturnApproval> returnApprovals, ReturnApprovalConvertCriteriaDTO convertCriteria);

	ReturnApprovalDTO getReturnApprovalDTOById(Integer returnApprovalId);



	
}
