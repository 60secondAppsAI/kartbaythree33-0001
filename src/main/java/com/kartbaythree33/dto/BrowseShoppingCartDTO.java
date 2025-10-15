package com.kartbaythree33.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseShoppingCartDTO {

	private Integer ownerId;

	private Integer shoppingCartId;

	private Integer shoppingCartStatus;
	
	private Integer nextOrPrevious;
}

