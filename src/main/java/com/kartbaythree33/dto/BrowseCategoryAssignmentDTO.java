package com.kartbaythree33.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseCategoryAssignmentDTO {

	private Integer ownerId;

	private Integer categoryAssignmentId;

	private Integer categoryAssignmentStatus;
	
	private Integer nextOrPrevious;
}

