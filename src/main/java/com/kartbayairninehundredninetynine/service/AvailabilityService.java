package com.kartbayairninehundredninetynine.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayairninehundredninetynine.domain.Availability;
import com.kartbayairninehundredninetynine.dto.AvailabilityDTO;
import com.kartbayairninehundredninetynine.dto.AvailabilitySearchDTO;
import com.kartbayairninehundredninetynine.dto.AvailabilityPageDTO;
import com.kartbayairninehundredninetynine.dto.AvailabilityConvertCriteriaDTO;
import com.kartbayairninehundredninetynine.service.GenericService;
import com.kartbayairninehundredninetynine.dto.common.RequestDTO;
import com.kartbayairninehundredninetynine.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AvailabilityService extends GenericService<Availability, Integer> {

	List<Availability> findAll();

	ResultDTO addAvailability(AvailabilityDTO availabilityDTO, RequestDTO requestDTO);

	ResultDTO updateAvailability(AvailabilityDTO availabilityDTO, RequestDTO requestDTO);

    Page<Availability> getAllAvailabilitys(Pageable pageable);

    Page<Availability> getAllAvailabilitys(Specification<Availability> spec, Pageable pageable);

	ResponseEntity<AvailabilityPageDTO> getAvailabilitys(AvailabilitySearchDTO availabilitySearchDTO);
	
	List<AvailabilityDTO> convertAvailabilitysToAvailabilityDTOs(List<Availability> availabilitys, AvailabilityConvertCriteriaDTO convertCriteria);

	AvailabilityDTO getAvailabilityDTOById(Integer availabilityId);







}





