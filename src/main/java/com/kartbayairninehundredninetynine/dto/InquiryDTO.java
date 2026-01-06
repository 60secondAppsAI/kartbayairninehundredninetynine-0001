package com.kartbayairninehundredninetynine.dto;

import java.util.List;
import java.util.Date;
import java.sql.Timestamp;
import java.time.Year;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class InquiryDTO {

	private Integer inquiryId;

	private String question;

	private String response;

	private Date responseDate;






}
