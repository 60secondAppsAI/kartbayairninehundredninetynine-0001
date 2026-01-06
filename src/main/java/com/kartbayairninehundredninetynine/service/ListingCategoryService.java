package com.kartbayairninehundredninetynine.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayairninehundredninetynine.domain.ListingCategory;
import com.kartbayairninehundredninetynine.dto.ListingCategoryDTO;
import com.kartbayairninehundredninetynine.dto.ListingCategorySearchDTO;
import com.kartbayairninehundredninetynine.dto.ListingCategoryPageDTO;
import com.kartbayairninehundredninetynine.dto.ListingCategoryConvertCriteriaDTO;
import com.kartbayairninehundredninetynine.service.GenericService;
import com.kartbayairninehundredninetynine.dto.common.RequestDTO;
import com.kartbayairninehundredninetynine.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ListingCategoryService extends GenericService<ListingCategory, Integer> {

	List<ListingCategory> findAll();

	ResultDTO addListingCategory(ListingCategoryDTO listingCategoryDTO, RequestDTO requestDTO);

	ResultDTO updateListingCategory(ListingCategoryDTO listingCategoryDTO, RequestDTO requestDTO);

    Page<ListingCategory> getAllListingCategorys(Pageable pageable);

    Page<ListingCategory> getAllListingCategorys(Specification<ListingCategory> spec, Pageable pageable);

	ResponseEntity<ListingCategoryPageDTO> getListingCategorys(ListingCategorySearchDTO listingCategorySearchDTO);
	
	List<ListingCategoryDTO> convertListingCategorysToListingCategoryDTOs(List<ListingCategory> listingCategorys, ListingCategoryConvertCriteriaDTO convertCriteria);

	ListingCategoryDTO getListingCategoryDTOById(Integer listingCategoryId);







}





