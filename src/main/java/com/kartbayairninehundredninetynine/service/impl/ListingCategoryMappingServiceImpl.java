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
import com.kartbayairninehundredninetynine.dao.ListingCategoryMappingDAO;
import com.kartbayairninehundredninetynine.domain.ListingCategoryMapping;
import com.kartbayairninehundredninetynine.dto.ListingCategoryMappingDTO;
import com.kartbayairninehundredninetynine.dto.ListingCategoryMappingSearchDTO;
import com.kartbayairninehundredninetynine.dto.ListingCategoryMappingPageDTO;
import com.kartbayairninehundredninetynine.dto.ListingCategoryMappingConvertCriteriaDTO;
import com.kartbayairninehundredninetynine.dto.common.RequestDTO;
import com.kartbayairninehundredninetynine.dto.common.ResultDTO;
import com.kartbayairninehundredninetynine.service.ListingCategoryMappingService;
import com.kartbayairninehundredninetynine.util.ControllerUtils;





@Service
public class ListingCategoryMappingServiceImpl extends GenericServiceImpl<ListingCategoryMapping, Integer> implements ListingCategoryMappingService {

    private final static Logger logger = LoggerFactory.getLogger(ListingCategoryMappingServiceImpl.class);

	@Autowired
	ListingCategoryMappingDAO listingCategoryMappingDao;

	


	@Override
	public GenericDAO<ListingCategoryMapping, Integer> getDAO() {
		return (GenericDAO<ListingCategoryMapping, Integer>) listingCategoryMappingDao;
	}
	
	public List<ListingCategoryMapping> findAll () {
		List<ListingCategoryMapping> listingCategoryMappings = listingCategoryMappingDao.findAll();
		
		return listingCategoryMappings;	
		
	}

	public ResultDTO addListingCategoryMapping(ListingCategoryMappingDTO listingCategoryMappingDTO, RequestDTO requestDTO) {

		ListingCategoryMapping listingCategoryMapping = new ListingCategoryMapping();

		listingCategoryMapping.setListingCategoryMappingId(listingCategoryMappingDTO.getListingCategoryMappingId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		listingCategoryMapping = listingCategoryMappingDao.save(listingCategoryMapping);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<ListingCategoryMapping> getAllListingCategoryMappings(Pageable pageable) {
		return listingCategoryMappingDao.findAll(pageable);
	}

	public Page<ListingCategoryMapping> getAllListingCategoryMappings(Specification<ListingCategoryMapping> spec, Pageable pageable) {
		return listingCategoryMappingDao.findAll(spec, pageable);
	}

	public ResponseEntity<ListingCategoryMappingPageDTO> getListingCategoryMappings(ListingCategoryMappingSearchDTO listingCategoryMappingSearchDTO) {
	
			Integer listingCategoryMappingId = listingCategoryMappingSearchDTO.getListingCategoryMappingId(); 
 			String sortBy = listingCategoryMappingSearchDTO.getSortBy();
			String sortOrder = listingCategoryMappingSearchDTO.getSortOrder();
			String searchQuery = listingCategoryMappingSearchDTO.getSearchQuery();
			Integer page = listingCategoryMappingSearchDTO.getPage();
			Integer size = listingCategoryMappingSearchDTO.getSize();

	        Specification<ListingCategoryMapping> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, listingCategoryMappingId, "listingCategoryMappingId"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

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

		Page<ListingCategoryMapping> listingCategoryMappings = this.getAllListingCategoryMappings(spec, pageable);
		
		//System.out.println(String.valueOf(listingCategoryMappings.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(listingCategoryMappings.getTotalPages()));
		
		List<ListingCategoryMapping> listingCategoryMappingsList = listingCategoryMappings.getContent();
		
		ListingCategoryMappingConvertCriteriaDTO convertCriteria = new ListingCategoryMappingConvertCriteriaDTO();
		List<ListingCategoryMappingDTO> listingCategoryMappingDTOs = this.convertListingCategoryMappingsToListingCategoryMappingDTOs(listingCategoryMappingsList,convertCriteria);
		
		ListingCategoryMappingPageDTO listingCategoryMappingPageDTO = new ListingCategoryMappingPageDTO();
		listingCategoryMappingPageDTO.setListingCategoryMappings(listingCategoryMappingDTOs);
		listingCategoryMappingPageDTO.setTotalElements(listingCategoryMappings.getTotalElements());
		return ResponseEntity.ok(listingCategoryMappingPageDTO);
	}

	public List<ListingCategoryMappingDTO> convertListingCategoryMappingsToListingCategoryMappingDTOs(List<ListingCategoryMapping> listingCategoryMappings, ListingCategoryMappingConvertCriteriaDTO convertCriteria) {
		
		List<ListingCategoryMappingDTO> listingCategoryMappingDTOs = new ArrayList<ListingCategoryMappingDTO>();
		
		for (ListingCategoryMapping listingCategoryMapping : listingCategoryMappings) {
			listingCategoryMappingDTOs.add(convertListingCategoryMappingToListingCategoryMappingDTO(listingCategoryMapping,convertCriteria));
		}
		
		return listingCategoryMappingDTOs;

	}
	
	public ListingCategoryMappingDTO convertListingCategoryMappingToListingCategoryMappingDTO(ListingCategoryMapping listingCategoryMapping, ListingCategoryMappingConvertCriteriaDTO convertCriteria) {
		
		ListingCategoryMappingDTO listingCategoryMappingDTO = new ListingCategoryMappingDTO();
		
		listingCategoryMappingDTO.setListingCategoryMappingId(listingCategoryMapping.getListingCategoryMappingId());

	

		
		return listingCategoryMappingDTO;
	}

	public ResultDTO updateListingCategoryMapping(ListingCategoryMappingDTO listingCategoryMappingDTO, RequestDTO requestDTO) {
		
		ListingCategoryMapping listingCategoryMapping = listingCategoryMappingDao.getById(listingCategoryMappingDTO.getListingCategoryMappingId());

		listingCategoryMapping.setListingCategoryMappingId(ControllerUtils.setValue(listingCategoryMapping.getListingCategoryMappingId(), listingCategoryMappingDTO.getListingCategoryMappingId()));



        listingCategoryMapping = listingCategoryMappingDao.save(listingCategoryMapping);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ListingCategoryMappingDTO getListingCategoryMappingDTOById(Integer listingCategoryMappingId) {
	
		ListingCategoryMapping listingCategoryMapping = listingCategoryMappingDao.getById(listingCategoryMappingId);
			
		
		ListingCategoryMappingConvertCriteriaDTO convertCriteria = new ListingCategoryMappingConvertCriteriaDTO();
		return(this.convertListingCategoryMappingToListingCategoryMappingDTO(listingCategoryMapping,convertCriteria));
	}







}
