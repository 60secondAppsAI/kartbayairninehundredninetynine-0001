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
import com.kartbayairninehundredninetynine.dao.InquiryDAO;
import com.kartbayairninehundredninetynine.domain.Inquiry;
import com.kartbayairninehundredninetynine.dto.InquiryDTO;
import com.kartbayairninehundredninetynine.dto.InquirySearchDTO;
import com.kartbayairninehundredninetynine.dto.InquiryPageDTO;
import com.kartbayairninehundredninetynine.dto.InquiryConvertCriteriaDTO;
import com.kartbayairninehundredninetynine.dto.common.RequestDTO;
import com.kartbayairninehundredninetynine.dto.common.ResultDTO;
import com.kartbayairninehundredninetynine.service.InquiryService;
import com.kartbayairninehundredninetynine.util.ControllerUtils;





@Service
public class InquiryServiceImpl extends GenericServiceImpl<Inquiry, Integer> implements InquiryService {

    private final static Logger logger = LoggerFactory.getLogger(InquiryServiceImpl.class);

	@Autowired
	InquiryDAO inquiryDao;

	


	@Override
	public GenericDAO<Inquiry, Integer> getDAO() {
		return (GenericDAO<Inquiry, Integer>) inquiryDao;
	}
	
	public List<Inquiry> findAll () {
		List<Inquiry> inquirys = inquiryDao.findAll();
		
		return inquirys;	
		
	}

	public ResultDTO addInquiry(InquiryDTO inquiryDTO, RequestDTO requestDTO) {

		Inquiry inquiry = new Inquiry();

		inquiry.setInquiryId(inquiryDTO.getInquiryId());


		inquiry.setQuestion(inquiryDTO.getQuestion());


		inquiry.setResponse(inquiryDTO.getResponse());


		inquiry.setResponseDate(inquiryDTO.getResponseDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		inquiry = inquiryDao.save(inquiry);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Inquiry> getAllInquirys(Pageable pageable) {
		return inquiryDao.findAll(pageable);
	}

	public Page<Inquiry> getAllInquirys(Specification<Inquiry> spec, Pageable pageable) {
		return inquiryDao.findAll(spec, pageable);
	}

	public ResponseEntity<InquiryPageDTO> getInquirys(InquirySearchDTO inquirySearchDTO) {
	
			Integer inquiryId = inquirySearchDTO.getInquiryId(); 
 			String question = inquirySearchDTO.getQuestion(); 
 			String response = inquirySearchDTO.getResponse(); 
   			String sortBy = inquirySearchDTO.getSortBy();
			String sortOrder = inquirySearchDTO.getSortOrder();
			String searchQuery = inquirySearchDTO.getSearchQuery();
			Integer page = inquirySearchDTO.getPage();
			Integer size = inquirySearchDTO.getSize();

	        Specification<Inquiry> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, inquiryId, "inquiryId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, question, "question"); 
			
			spec = ControllerUtils.andIfNecessary(spec, response, "response"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("question")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("response")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<Inquiry> inquirys = this.getAllInquirys(spec, pageable);
		
		//System.out.println(String.valueOf(inquirys.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(inquirys.getTotalPages()));
		
		List<Inquiry> inquirysList = inquirys.getContent();
		
		InquiryConvertCriteriaDTO convertCriteria = new InquiryConvertCriteriaDTO();
		List<InquiryDTO> inquiryDTOs = this.convertInquirysToInquiryDTOs(inquirysList,convertCriteria);
		
		InquiryPageDTO inquiryPageDTO = new InquiryPageDTO();
		inquiryPageDTO.setInquirys(inquiryDTOs);
		inquiryPageDTO.setTotalElements(inquirys.getTotalElements());
		return ResponseEntity.ok(inquiryPageDTO);
	}

	public List<InquiryDTO> convertInquirysToInquiryDTOs(List<Inquiry> inquirys, InquiryConvertCriteriaDTO convertCriteria) {
		
		List<InquiryDTO> inquiryDTOs = new ArrayList<InquiryDTO>();
		
		for (Inquiry inquiry : inquirys) {
			inquiryDTOs.add(convertInquiryToInquiryDTO(inquiry,convertCriteria));
		}
		
		return inquiryDTOs;

	}
	
	public InquiryDTO convertInquiryToInquiryDTO(Inquiry inquiry, InquiryConvertCriteriaDTO convertCriteria) {
		
		InquiryDTO inquiryDTO = new InquiryDTO();
		
		inquiryDTO.setInquiryId(inquiry.getInquiryId());

	
		inquiryDTO.setQuestion(inquiry.getQuestion());

	
		inquiryDTO.setResponse(inquiry.getResponse());

	
		inquiryDTO.setResponseDate(inquiry.getResponseDate());

	

		
		return inquiryDTO;
	}

	public ResultDTO updateInquiry(InquiryDTO inquiryDTO, RequestDTO requestDTO) {
		
		Inquiry inquiry = inquiryDao.getById(inquiryDTO.getInquiryId());

		inquiry.setInquiryId(ControllerUtils.setValue(inquiry.getInquiryId(), inquiryDTO.getInquiryId()));

		inquiry.setQuestion(ControllerUtils.setValue(inquiry.getQuestion(), inquiryDTO.getQuestion()));

		inquiry.setResponse(ControllerUtils.setValue(inquiry.getResponse(), inquiryDTO.getResponse()));

		inquiry.setResponseDate(ControllerUtils.setValue(inquiry.getResponseDate(), inquiryDTO.getResponseDate()));



        inquiry = inquiryDao.save(inquiry);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public InquiryDTO getInquiryDTOById(Integer inquiryId) {
	
		Inquiry inquiry = inquiryDao.getById(inquiryId);
			
		
		InquiryConvertCriteriaDTO convertCriteria = new InquiryConvertCriteriaDTO();
		return(this.convertInquiryToInquiryDTO(inquiry,convertCriteria));
	}







}
