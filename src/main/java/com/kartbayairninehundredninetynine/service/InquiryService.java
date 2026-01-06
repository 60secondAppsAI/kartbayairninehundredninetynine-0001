package com.kartbayairninehundredninetynine.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayairninehundredninetynine.domain.Inquiry;
import com.kartbayairninehundredninetynine.dto.InquiryDTO;
import com.kartbayairninehundredninetynine.dto.InquirySearchDTO;
import com.kartbayairninehundredninetynine.dto.InquiryPageDTO;
import com.kartbayairninehundredninetynine.dto.InquiryConvertCriteriaDTO;
import com.kartbayairninehundredninetynine.service.GenericService;
import com.kartbayairninehundredninetynine.dto.common.RequestDTO;
import com.kartbayairninehundredninetynine.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface InquiryService extends GenericService<Inquiry, Integer> {

	List<Inquiry> findAll();

	ResultDTO addInquiry(InquiryDTO inquiryDTO, RequestDTO requestDTO);

	ResultDTO updateInquiry(InquiryDTO inquiryDTO, RequestDTO requestDTO);

    Page<Inquiry> getAllInquirys(Pageable pageable);

    Page<Inquiry> getAllInquirys(Specification<Inquiry> spec, Pageable pageable);

	ResponseEntity<InquiryPageDTO> getInquirys(InquirySearchDTO inquirySearchDTO);
	
	List<InquiryDTO> convertInquirysToInquiryDTOs(List<Inquiry> inquirys, InquiryConvertCriteriaDTO convertCriteria);

	InquiryDTO getInquiryDTOById(Integer inquiryId);







}





