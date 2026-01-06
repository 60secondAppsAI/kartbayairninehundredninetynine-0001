package com.kartbayairninehundredninetynine.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayairninehundredninetynine.domain.TicketResponse;
import com.kartbayairninehundredninetynine.dto.TicketResponseDTO;
import com.kartbayairninehundredninetynine.dto.TicketResponseSearchDTO;
import com.kartbayairninehundredninetynine.dto.TicketResponsePageDTO;
import com.kartbayairninehundredninetynine.dto.TicketResponseConvertCriteriaDTO;
import com.kartbayairninehundredninetynine.service.GenericService;
import com.kartbayairninehundredninetynine.dto.common.RequestDTO;
import com.kartbayairninehundredninetynine.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface TicketResponseService extends GenericService<TicketResponse, Integer> {

	List<TicketResponse> findAll();

	ResultDTO addTicketResponse(TicketResponseDTO ticketResponseDTO, RequestDTO requestDTO);

	ResultDTO updateTicketResponse(TicketResponseDTO ticketResponseDTO, RequestDTO requestDTO);

    Page<TicketResponse> getAllTicketResponses(Pageable pageable);

    Page<TicketResponse> getAllTicketResponses(Specification<TicketResponse> spec, Pageable pageable);

	ResponseEntity<TicketResponsePageDTO> getTicketResponses(TicketResponseSearchDTO ticketResponseSearchDTO);
	
	List<TicketResponseDTO> convertTicketResponsesToTicketResponseDTOs(List<TicketResponse> ticketResponses, TicketResponseConvertCriteriaDTO convertCriteria);

	TicketResponseDTO getTicketResponseDTOById(Integer ticketResponseId);







}





