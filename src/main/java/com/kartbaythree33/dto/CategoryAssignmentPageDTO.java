package com.kartbaythree33.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class CategoryAssignmentPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<CategoryAssignmentDTO> categoryAssignments;
}





