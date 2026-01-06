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
import com.kartbayairninehundredninetynine.dao.HostVerificationDAO;
import com.kartbayairninehundredninetynine.domain.HostVerification;
import com.kartbayairninehundredninetynine.dto.HostVerificationDTO;
import com.kartbayairninehundredninetynine.dto.HostVerificationSearchDTO;
import com.kartbayairninehundredninetynine.dto.HostVerificationPageDTO;
import com.kartbayairninehundredninetynine.dto.HostVerificationConvertCriteriaDTO;
import com.kartbayairninehundredninetynine.dto.common.RequestDTO;
import com.kartbayairninehundredninetynine.dto.common.ResultDTO;
import com.kartbayairninehundredninetynine.service.HostVerificationService;
import com.kartbayairninehundredninetynine.util.ControllerUtils;





@Service
public class HostVerificationServiceImpl extends GenericServiceImpl<HostVerification, Integer> implements HostVerificationService {

    private final static Logger logger = LoggerFactory.getLogger(HostVerificationServiceImpl.class);

	@Autowired
	HostVerificationDAO hostVerificationDao;

	


	@Override
	public GenericDAO<HostVerification, Integer> getDAO() {
		return (GenericDAO<HostVerification, Integer>) hostVerificationDao;
	}
	
	public List<HostVerification> findAll () {
		List<HostVerification> hostVerifications = hostVerificationDao.findAll();
		
		return hostVerifications;	
		
	}

	public ResultDTO addHostVerification(HostVerificationDTO hostVerificationDTO, RequestDTO requestDTO) {

		HostVerification hostVerification = new HostVerification();

		hostVerification.setHostVerificationId(hostVerificationDTO.getHostVerificationId());


		hostVerification.setVerificationType(hostVerificationDTO.getVerificationType());


		hostVerification.setStatus(hostVerificationDTO.getStatus());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		hostVerification = hostVerificationDao.save(hostVerification);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<HostVerification> getAllHostVerifications(Pageable pageable) {
		return hostVerificationDao.findAll(pageable);
	}

	public Page<HostVerification> getAllHostVerifications(Specification<HostVerification> spec, Pageable pageable) {
		return hostVerificationDao.findAll(spec, pageable);
	}

	public ResponseEntity<HostVerificationPageDTO> getHostVerifications(HostVerificationSearchDTO hostVerificationSearchDTO) {
	
			Integer hostVerificationId = hostVerificationSearchDTO.getHostVerificationId(); 
 			String verificationType = hostVerificationSearchDTO.getVerificationType(); 
 			String status = hostVerificationSearchDTO.getStatus(); 
 			String sortBy = hostVerificationSearchDTO.getSortBy();
			String sortOrder = hostVerificationSearchDTO.getSortOrder();
			String searchQuery = hostVerificationSearchDTO.getSearchQuery();
			Integer page = hostVerificationSearchDTO.getPage();
			Integer size = hostVerificationSearchDTO.getSize();

	        Specification<HostVerification> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, hostVerificationId, "hostVerificationId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, verificationType, "verificationType"); 
			
			spec = ControllerUtils.andIfNecessary(spec, status, "status"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("verificationType")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("status")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<HostVerification> hostVerifications = this.getAllHostVerifications(spec, pageable);
		
		//System.out.println(String.valueOf(hostVerifications.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(hostVerifications.getTotalPages()));
		
		List<HostVerification> hostVerificationsList = hostVerifications.getContent();
		
		HostVerificationConvertCriteriaDTO convertCriteria = new HostVerificationConvertCriteriaDTO();
		List<HostVerificationDTO> hostVerificationDTOs = this.convertHostVerificationsToHostVerificationDTOs(hostVerificationsList,convertCriteria);
		
		HostVerificationPageDTO hostVerificationPageDTO = new HostVerificationPageDTO();
		hostVerificationPageDTO.setHostVerifications(hostVerificationDTOs);
		hostVerificationPageDTO.setTotalElements(hostVerifications.getTotalElements());
		return ResponseEntity.ok(hostVerificationPageDTO);
	}

	public List<HostVerificationDTO> convertHostVerificationsToHostVerificationDTOs(List<HostVerification> hostVerifications, HostVerificationConvertCriteriaDTO convertCriteria) {
		
		List<HostVerificationDTO> hostVerificationDTOs = new ArrayList<HostVerificationDTO>();
		
		for (HostVerification hostVerification : hostVerifications) {
			hostVerificationDTOs.add(convertHostVerificationToHostVerificationDTO(hostVerification,convertCriteria));
		}
		
		return hostVerificationDTOs;

	}
	
	public HostVerificationDTO convertHostVerificationToHostVerificationDTO(HostVerification hostVerification, HostVerificationConvertCriteriaDTO convertCriteria) {
		
		HostVerificationDTO hostVerificationDTO = new HostVerificationDTO();
		
		hostVerificationDTO.setHostVerificationId(hostVerification.getHostVerificationId());

	
		hostVerificationDTO.setVerificationType(hostVerification.getVerificationType());

	
		hostVerificationDTO.setStatus(hostVerification.getStatus());

	

		
		return hostVerificationDTO;
	}

	public ResultDTO updateHostVerification(HostVerificationDTO hostVerificationDTO, RequestDTO requestDTO) {
		
		HostVerification hostVerification = hostVerificationDao.getById(hostVerificationDTO.getHostVerificationId());

		hostVerification.setHostVerificationId(ControllerUtils.setValue(hostVerification.getHostVerificationId(), hostVerificationDTO.getHostVerificationId()));

		hostVerification.setVerificationType(ControllerUtils.setValue(hostVerification.getVerificationType(), hostVerificationDTO.getVerificationType()));

		hostVerification.setStatus(ControllerUtils.setValue(hostVerification.getStatus(), hostVerificationDTO.getStatus()));



        hostVerification = hostVerificationDao.save(hostVerification);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public HostVerificationDTO getHostVerificationDTOById(Integer hostVerificationId) {
	
		HostVerification hostVerification = hostVerificationDao.getById(hostVerificationId);
			
		
		HostVerificationConvertCriteriaDTO convertCriteria = new HostVerificationConvertCriteriaDTO();
		return(this.convertHostVerificationToHostVerificationDTO(hostVerification,convertCriteria));
	}







}
