package com.kartbayairninehundredninetynine.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayairninehundredninetynine.domain.ListingCategoryMapping;
import com.kartbayairninehundredninetynine.dto.ListingCategoryMappingDTO;
import com.kartbayairninehundredninetynine.dto.ListingCategoryMappingSearchDTO;
import com.kartbayairninehundredninetynine.dto.ListingCategoryMappingPageDTO;
import com.kartbayairninehundredninetynine.dto.ListingCategoryMappingConvertCriteriaDTO;
import com.kartbayairninehundredninetynine.service.GenericService;
import com.kartbayairninehundredninetynine.dto.common.RequestDTO;
import com.kartbayairninehundredninetynine.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ListingCategoryMappingService extends GenericService<ListingCategoryMapping, Integer> {

	List<ListingCategoryMapping> findAll();

	ResultDTO addListingCategoryMapping(ListingCategoryMappingDTO listingCategoryMappingDTO, RequestDTO requestDTO);

	ResultDTO updateListingCategoryMapping(ListingCategoryMappingDTO listingCategoryMappingDTO, RequestDTO requestDTO);

    Page<ListingCategoryMapping> getAllListingCategoryMappings(Pageable pageable);

    Page<ListingCategoryMapping> getAllListingCategoryMappings(Specification<ListingCategoryMapping> spec, Pageable pageable);

	ResponseEntity<ListingCategoryMappingPageDTO> getListingCategoryMappings(ListingCategoryMappingSearchDTO listingCategoryMappingSearchDTO);
	
	List<ListingCategoryMappingDTO> convertListingCategoryMappingsToListingCategoryMappingDTOs(List<ListingCategoryMapping> listingCategoryMappings, ListingCategoryMappingConvertCriteriaDTO convertCriteria);

	ListingCategoryMappingDTO getListingCategoryMappingDTOById(Integer listingCategoryMappingId);







}





