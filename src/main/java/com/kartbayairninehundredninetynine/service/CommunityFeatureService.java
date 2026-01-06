package com.kartbayairninehundredninetynine.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayairninehundredninetynine.domain.CommunityFeature;
import com.kartbayairninehundredninetynine.dto.CommunityFeatureDTO;
import com.kartbayairninehundredninetynine.dto.CommunityFeatureSearchDTO;
import com.kartbayairninehundredninetynine.dto.CommunityFeaturePageDTO;
import com.kartbayairninehundredninetynine.dto.CommunityFeatureConvertCriteriaDTO;
import com.kartbayairninehundredninetynine.service.GenericService;
import com.kartbayairninehundredninetynine.dto.common.RequestDTO;
import com.kartbayairninehundredninetynine.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CommunityFeatureService extends GenericService<CommunityFeature, Integer> {

	List<CommunityFeature> findAll();

	ResultDTO addCommunityFeature(CommunityFeatureDTO communityFeatureDTO, RequestDTO requestDTO);

	ResultDTO updateCommunityFeature(CommunityFeatureDTO communityFeatureDTO, RequestDTO requestDTO);

    Page<CommunityFeature> getAllCommunityFeatures(Pageable pageable);

    Page<CommunityFeature> getAllCommunityFeatures(Specification<CommunityFeature> spec, Pageable pageable);

	ResponseEntity<CommunityFeaturePageDTO> getCommunityFeatures(CommunityFeatureSearchDTO communityFeatureSearchDTO);
	
	List<CommunityFeatureDTO> convertCommunityFeaturesToCommunityFeatureDTOs(List<CommunityFeature> communityFeatures, CommunityFeatureConvertCriteriaDTO convertCriteria);

	CommunityFeatureDTO getCommunityFeatureDTOById(Integer communityFeatureId);







}





