package com.kartbayairninehundredninetynine.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class InquiryPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<InquiryDTO> inquirys;
}





