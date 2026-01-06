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
import com.kartbayairninehundredninetynine.dao.ReferralDAO;
import com.kartbayairninehundredninetynine.domain.Referral;
import com.kartbayairninehundredninetynine.dto.ReferralDTO;
import com.kartbayairninehundredninetynine.dto.ReferralSearchDTO;
import com.kartbayairninehundredninetynine.dto.ReferralPageDTO;
import com.kartbayairninehundredninetynine.dto.ReferralConvertCriteriaDTO;
import com.kartbayairninehundredninetynine.dto.common.RequestDTO;
import com.kartbayairninehundredninetynine.dto.common.ResultDTO;
import com.kartbayairninehundredninetynine.service.ReferralService;
import com.kartbayairninehundredninetynine.util.ControllerUtils;





@Service
public class ReferralServiceImpl extends GenericServiceImpl<Referral, Integer> implements ReferralService {

    private final static Logger logger = LoggerFactory.getLogger(ReferralServiceImpl.class);

	@Autowired
	ReferralDAO referralDao;

	


	@Override
	public GenericDAO<Referral, Integer> getDAO() {
		return (GenericDAO<Referral, Integer>) referralDao;
	}
	
	public List<Referral> findAll () {
		List<Referral> referrals = referralDao.findAll();
		
		return referrals;	
		
	}

	public ResultDTO addReferral(ReferralDTO referralDTO, RequestDTO requestDTO) {

		Referral referral = new Referral();

		referral.setReferralId(referralDTO.getReferralId());


		referral.setReferralDate(referralDTO.getReferralDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		referral = referralDao.save(referral);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Referral> getAllReferrals(Pageable pageable) {
		return referralDao.findAll(pageable);
	}

	public Page<Referral> getAllReferrals(Specification<Referral> spec, Pageable pageable) {
		return referralDao.findAll(spec, pageable);
	}

	public ResponseEntity<ReferralPageDTO> getReferrals(ReferralSearchDTO referralSearchDTO) {
	
			Integer referralId = referralSearchDTO.getReferralId(); 
   			String sortBy = referralSearchDTO.getSortBy();
			String sortOrder = referralSearchDTO.getSortOrder();
			String searchQuery = referralSearchDTO.getSearchQuery();
			Integer page = referralSearchDTO.getPage();
			Integer size = referralSearchDTO.getSize();

	        Specification<Referral> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, referralId, "referralId"); 
			
 			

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

		Page<Referral> referrals = this.getAllReferrals(spec, pageable);
		
		//System.out.println(String.valueOf(referrals.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(referrals.getTotalPages()));
		
		List<Referral> referralsList = referrals.getContent();
		
		ReferralConvertCriteriaDTO convertCriteria = new ReferralConvertCriteriaDTO();
		List<ReferralDTO> referralDTOs = this.convertReferralsToReferralDTOs(referralsList,convertCriteria);
		
		ReferralPageDTO referralPageDTO = new ReferralPageDTO();
		referralPageDTO.setReferrals(referralDTOs);
		referralPageDTO.setTotalElements(referrals.getTotalElements());
		return ResponseEntity.ok(referralPageDTO);
	}

	public List<ReferralDTO> convertReferralsToReferralDTOs(List<Referral> referrals, ReferralConvertCriteriaDTO convertCriteria) {
		
		List<ReferralDTO> referralDTOs = new ArrayList<ReferralDTO>();
		
		for (Referral referral : referrals) {
			referralDTOs.add(convertReferralToReferralDTO(referral,convertCriteria));
		}
		
		return referralDTOs;

	}
	
	public ReferralDTO convertReferralToReferralDTO(Referral referral, ReferralConvertCriteriaDTO convertCriteria) {
		
		ReferralDTO referralDTO = new ReferralDTO();
		
		referralDTO.setReferralId(referral.getReferralId());

	
		referralDTO.setReferralDate(referral.getReferralDate());

	

		
		return referralDTO;
	}

	public ResultDTO updateReferral(ReferralDTO referralDTO, RequestDTO requestDTO) {
		
		Referral referral = referralDao.getById(referralDTO.getReferralId());

		referral.setReferralId(ControllerUtils.setValue(referral.getReferralId(), referralDTO.getReferralId()));

		referral.setReferralDate(ControllerUtils.setValue(referral.getReferralDate(), referralDTO.getReferralDate()));



        referral = referralDao.save(referral);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public ReferralDTO getReferralDTOById(Integer referralId) {
	
		Referral referral = referralDao.getById(referralId);
			
		
		ReferralConvertCriteriaDTO convertCriteria = new ReferralConvertCriteriaDTO();
		return(this.convertReferralToReferralDTO(referral,convertCriteria));
	}







}
