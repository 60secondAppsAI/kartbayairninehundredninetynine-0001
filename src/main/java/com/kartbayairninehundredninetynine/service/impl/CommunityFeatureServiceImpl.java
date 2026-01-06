package com.kartbayairninehundredninetynine.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.kartbayairninehundredninetynine.dao.GenericDAO;
import com.kartbayairninehundredninetynine.service.GenericService;
import com.kartbayairninehundredninetynine.service.impl.GenericServiceImpl;
import com.kartbayairninehundredninetynine.dao.CommunityFeatureDAO;
import com.kartbayairninehundredninetynine.domain.CommunityFeature;
import com.kartbayairninehundredninetynine.dto.CommunityFeatureDTO;
import com.kartbayairninehundredninetynine.dto.CommunityFeatureSearchDTO;
import com.kartbayairninehundredninetynine.dto.CommunityFeaturePageDTO;
import com.kartbayairninehundredninetynine.dto.CommunityFeatureConvertCriteriaDTO;
import com.kartbayairninehundredninetynine.dto.common.RequestDTO;
import com.kartbayairninehundredninetynine.dto.common.ResultDTO;
import com.kartbayairninehundredninetynine.service.CommunityFeatureService;
import com.kartbayairninehundredninetynine.util.ControllerUtils;





@Service
public class CommunityFeatureServiceImpl extends GenericServiceImpl<CommunityFeature, Integer> implements CommunityFeatureService {

    private final static Logger logger = LoggerFactory.getLogger(CommunityFeatureServiceImpl.class);

	@Autowired
	CommunityFeatureDAO communityFeatureDao;

	


	@Override
	public GenericDAO<CommunityFeature, Integer> getDAO() {
		return (GenericDAO<CommunityFeature, Integer>) communityFeatureDao;
	}
	
	public List<CommunityFeature> findAll () {
		List<CommunityFeature> communityFeatures = communityFeatureDao.findAll();
		
		return communityFeatures;	
		
	}

	public ResultDTO addCommunityFeature(CommunityFeatureDTO communityFeatureDTO, RequestDTO requestDTO) {

		CommunityFeature communityFeature = new CommunityFeature();

		communityFeature.setCommunityFeatureId(communityFeatureDTO.getCommunityFeatureId());


		communityFeature.setFeatureName(communityFeatureDTO.getFeatureName());


		communityFeature.setFeatureDescription(communityFeatureDTO.getFeatureDescription());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		communityFeature = communityFeatureDao.save(communityFeature);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<CommunityFeature> getAllCommunityFeatures(Pageable pageable) {
		return communityFeatureDao.findAll(pageable);
	}

	public Page<CommunityFeature> getAllCommunityFeatures(Specification<CommunityFeature> spec, Pageable pageable) {
		return communityFeatureDao.findAll(spec, pageable);
	}

	public ResponseEntity<CommunityFeaturePageDTO> getCommunityFeatures(CommunityFeatureSearchDTO communityFeatureSearchDTO) {
	
			Integer communityFeatureId = communityFeatureSearchDTO.getCommunityFeatureId(); 
 			String featureName = communityFeatureSearchDTO.getFeatureName(); 
 			String featureDescription = communityFeatureSearchDTO.getFeatureDescription(); 
 			String sortBy = communityFeatureSearchDTO.getSortBy();
			String sortOrder = communityFeatureSearchDTO.getSortOrder();
			String searchQuery = communityFeatureSearchDTO.getSearchQuery();
			Integer page = communityFeatureSearchDTO.getPage();
			Integer size = communityFeatureSearchDTO.getSize();

	        Specification<CommunityFeature> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, communityFeatureId, "communityFeatureId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, featureName, "featureName"); 
			
			spec = ControllerUtils.andIfNecessary(spec, featureDescription, "featureDescription"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("featureName")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("featureDescription")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<CommunityFeature> communityFeatures = this.getAllCommunityFeatures(spec, pageable);
		
		//System.out.println(String.valueOf(communityFeatures.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(communityFeatures.getTotalPages()));
		
		List<CommunityFeature> communityFeaturesList = communityFeatures.getContent();
		
		CommunityFeatureConvertCriteriaDTO convertCriteria = new CommunityFeatureConvertCriteriaDTO();
		List<CommunityFeatureDTO> communityFeatureDTOs = this.convertCommunityFeaturesToCommunityFeatureDTOs(communityFeaturesList,convertCriteria);
		
		CommunityFeaturePageDTO communityFeaturePageDTO = new CommunityFeaturePageDTO();
		communityFeaturePageDTO.setCommunityFeatures(communityFeatureDTOs);
		communityFeaturePageDTO.setTotalElements(communityFeatures.getTotalElements());
		return ResponseEntity.ok(communityFeaturePageDTO);
	}

	public List<CommunityFeatureDTO> convertCommunityFeaturesToCommunityFeatureDTOs(List<CommunityFeature> communityFeatures, CommunityFeatureConvertCriteriaDTO convertCriteria) {
		
		List<CommunityFeatureDTO> communityFeatureDTOs = new ArrayList<CommunityFeatureDTO>();
		
		for (CommunityFeature communityFeature : communityFeatures) {
			communityFeatureDTOs.add(convertCommunityFeatureToCommunityFeatureDTO(communityFeature,convertCriteria));
		}
		
		return communityFeatureDTOs;

	}
	
	public CommunityFeatureDTO convertCommunityFeatureToCommunityFeatureDTO(CommunityFeature communityFeature, CommunityFeatureConvertCriteriaDTO convertCriteria) {
		
		CommunityFeatureDTO communityFeatureDTO = new CommunityFeatureDTO();
		
		communityFeatureDTO.setCommunityFeatureId(communityFeature.getCommunityFeatureId());

	
		communityFeatureDTO.setFeatureName(communityFeature.getFeatureName());

	
		communityFeatureDTO.setFeatureDescription(communityFeature.getFeatureDescription());

	

		
		return communityFeatureDTO;
	}

	public ResultDTO updateCommunityFeature(CommunityFeatureDTO communityFeatureDTO, RequestDTO requestDTO) {
		
		CommunityFeature communityFeature = communityFeatureDao.getById(communityFeatureDTO.getCommunityFeatureId());

		communityFeature.setCommunityFeatureId(ControllerUtils.setValue(communityFeature.getCommunityFeatureId(), communityFeatureDTO.getCommunityFeatureId()));

		communityFeature.setFeatureName(ControllerUtils.setValue(communityFeature.getFeatureName(), communityFeatureDTO.getFeatureName()));

		communityFeature.setFeatureDescription(ControllerUtils.setValue(communityFeature.getFeatureDescription(), communityFeatureDTO.getFeatureDescription()));



        communityFeature = communityFeatureDao.save(communityFeature);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public CommunityFeatureDTO getCommunityFeatureDTOById(Integer communityFeatureId) {
	
		CommunityFeature communityFeature = communityFeatureDao.getById(communityFeatureId);
			
		
		CommunityFeatureConvertCriteriaDTO convertCriteria = new CommunityFeatureConvertCriteriaDTO();
		return(this.convertCommunityFeatureToCommunityFeatureDTO(communityFeature,convertCriteria));
	}







}
