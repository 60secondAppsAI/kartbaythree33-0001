package com.kartbaythree33.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseReturnApprovalDTO {

	private Integer ownerId;

	private Integer returnApprovalId;

	private Integer returnApprovalStatus;
	
	private Integer nextOrPrevious;
}

