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
import com.kartbayairninehundredninetynine.dao.ListingCategoryDAO;
import com.kartbayairninehundredninetynine.domain.ListingCategory;
import com.kartbayairninehundredninetynine.dto.ListingCategoryDTO;
import com.kartbayairninehundredninetynine.dto.ListingCategorySearchDTO;
import com.kartbayairninehundredninetynine.dto.ListingCategoryPageDTO;
import com.kartbayairninehundredninetynine.dto.ListingCategoryConvertCriteriaDTO;
import com.kartbayairninehundredninetynine.dto.common.RequestDTO;
import com.kartbayairninehundredninetynine.dto.common.ResultDTO;
import com.kartbayairninehundredninetynine.service.ListingCategoryService;
import com.kartbayairninehundredninetynine.util.ControllerUtils;





@Service
public class ListingCategoryServiceImpl extends GenericServiceImpl<ListingCategory, Integer> implements ListingCategoryService {

    private final static Logger logger = LoggerFactory.getLogger(ListingCategoryServiceImpl.class);

	@Autowired
	ListingCategoryDAO listingCategoryDao;

	


	@Override
	public GenericDAO<ListingCategory, Integer> getDAO() {
		return (GenericDAO<ListingCategory, Integer>) listingCategoryDao;
	}
	
	public List<ListingCategory> findAll () {
		List<ListingCategory> listingCategorys = listingCategoryDao.findAll();
		
		return listingCategorys;	
		
	}

	public ResultDTO addListingCategory(ListingCategoryDTO listingCategoryDTO, RequestDTO requestDTO) {

		ListingCategory listingCategory = new ListingCategory();

		listingCategory.setListingCategoryId(listingCategoryDTO.getListingCategoryId());


		listingCategory.setName(listingCategoryDTO.getName());


		listingCategory.setDescription(listingCategoryDTO.getDescription());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		listingCategory = listingCategoryDao.save(listingCategory);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<ListingCategory> getAllListingCategorys(Pageable pageable) {
		return listingCategoryDao.findAll(pageable);
	}

	public Page<ListingCategory> getAllListingCategorys(Specification<ListingCategory> spec, Pageable pageable) {
		return listingCategoryDao.findAll(spec, pageable);
	}

	public ResponseEntity<ListingCategoryPageDTO> getListingCategorys(ListingCategorySearchDTO listingCategorySearchDTO) {
	
			Integer listingCategoryId = listingCategorySearchDTO.getListingCategoryId(); 
 			String name = listingCategorySearchDTO.getName(); 
 			String description = listingCategorySearchDTO.getDescription(); 
 			String sortBy = listingCategorySearchDTO.getSortBy();
			String sortOrder = listingCategorySearchDTO.getSortOrder();
			String searchQuery = listingCategorySearchDTO.getSearchQuery();
			Integer page = listingCategorySearchDTO.getPage();
			Integer size = listingCategorySearchDTO.getSize();

	        Specification<ListingCategory> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, listingCategoryId, "listingCategoryId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, description, "description"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("description")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<ListingCategory> listingCategorys = this.getAllListingCategorys(spec, pageable);
		
		//System.out.println(String.valueOf(listingCategorys.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(listingCategorys.getTotalPages()));
		
		List<ListingCategory> listingCategorysList = listingCategorys.getContent();
		
		ListingCategoryConvertCriteriaDTO convertCriteria = new ListingCategoryConvertCriteriaDTO();
		List<ListingCategoryDTO> listingCategoryDTOs = this.convertListingCategorysToListingCategoryDTOs(listingCategorysList,convertCriteria);
		
		ListingCategoryPageDTO listingCategoryPageDTO = new ListingCategoryPageDTO();
		listingCategoryPageDTO.setListingCategorys(listingCategoryDTOs);
		listingCategoryPageDTO.setTotalElements(listingCategorys.getTotalElements());
		return ResponseEntity.ok(listingCategoryPageDTO);
	}

	public List<ListingCategoryDTO> convertListingCategorysToListingCategoryDTOs(List<ListingCategory> listingCategorys, ListingCategoryConvertCriteriaDTO convertCriteria) {
		
		List<ListingCategoryDTO> listingCategoryDTOs = new ArrayList<ListingCategoryDTO>();
		
		for (ListingCategory listingCategory : listingCategorys) {
			listingCategoryDTOs.add(convertListingCategoryToListingCategoryDTO(listingCategory,convertCriteria));
		}
		
		return listingCategoryDTOs;

	}
	
	public ListingCategoryDTO convertListingCategoryToListingCategoryDTO(ListingCategory listingCategory, ListingCategoryConvertCriteriaDTO convertCriteria) {
		
		ListingCategoryDTO listingCategoryDTO = new ListingCategoryDTO();
		
		listingCategoryDTO.setListingCategoryId(listingCategory.getListingCategoryId());

	
		listingCategoryDTO.setName(listingCategory.getName());

	
		listingCategoryDTO.setDescription(listingCategory.getDescription());

	

		
		return listingCategoryDTO;
	}

	public ResultDTO updateListingCategory(ListingCategoryDTO listingCategoryDTO, RequestDTO requestDTO) {
		
		ListingCategory listingCategory = listingCategoryDao.getById(listingCategoryDTO.getListingCategoryId());

		listingCategory.setListingCategoryId(ControllerUtils.setValue(listingCategory.getListingCategoryId(), listingCategoryDTO.getListingCategoryId()));

		listingCategory.setName(ControllerUtils.setValue(listingCategory.getName(), listingCategoryDTO.getName()));

		listingCategory.setDescription(ControllerUtils.setValue(listingCategory.getDescription(), listingCategoryDTO.getDescription()));



        listingCategory = listingCategoryDao.save(listingCategory);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ListingCategoryDTO getListingCategoryDTOById(Integer listingCategoryId) {
	
		ListingCategory listingCategory = listingCategoryDao.getById(listingCategoryId);
			
		
		ListingCategoryConvertCriteriaDTO convertCriteria = new ListingCategoryConvertCriteriaDTO();
		return(this.convertListingCategoryToListingCategoryDTO(listingCategory,convertCriteria));
	}







}
