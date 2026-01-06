package com.kartbayairninehundredninetynine.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayairninehundredninetynine.domain.GuestProfile;
import com.kartbayairninehundredninetynine.dto.GuestProfileDTO;
import com.kartbayairninehundredninetynine.dto.GuestProfileSearchDTO;
import com.kartbayairninehundredninetynine.dto.GuestProfilePageDTO;
import com.kartbayairninehundredninetynine.dto.GuestProfileConvertCriteriaDTO;
import com.kartbayairninehundredninetynine.service.GenericService;
import com.kartbayairninehundredninetynine.dto.common.RequestDTO;
import com.kartbayairninehundredninetynine.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface GuestProfileService extends GenericService<GuestProfile, Integer> {

	List<GuestProfile> findAll();

	ResultDTO addGuestProfile(GuestProfileDTO guestProfileDTO, RequestDTO requestDTO);

	ResultDTO updateGuestProfile(GuestProfileDTO guestProfileDTO, RequestDTO requestDTO);

    Page<GuestProfile> getAllGuestProfiles(Pageable pageable);

    Page<GuestProfile> getAllGuestProfiles(Specification<GuestProfile> spec, Pageable pageable);

	ResponseEntity<GuestProfilePageDTO> getGuestProfiles(GuestProfileSearchDTO guestProfileSearchDTO);
	
	List<GuestProfileDTO> convertGuestProfilesToGuestProfileDTOs(List<GuestProfile> guestProfiles, GuestProfileConvertCriteriaDTO convertCriteria);

	GuestProfileDTO getGuestProfileDTOById(Integer guestProfileId);







}





