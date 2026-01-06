package com.kartbayairninehundredninetynine.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayairninehundredninetynine.domain.Referral;
import com.kartbayairninehundredninetynine.dto.ReferralDTO;
import com.kartbayairninehundredninetynine.dto.ReferralSearchDTO;
import com.kartbayairninehundredninetynine.dto.ReferralPageDTO;
import com.kartbayairninehundredninetynine.dto.ReferralConvertCriteriaDTO;
import com.kartbayairninehundredninetynine.service.GenericService;
import com.kartbayairninehundredninetynine.dto.common.RequestDTO;
import com.kartbayairninehundredninetynine.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface ReferralService extends GenericService<Referral, Integer> {

	List<Referral> findAll();

	ResultDTO addReferral(ReferralDTO referralDTO, RequestDTO requestDTO);

	ResultDTO updateReferral(ReferralDTO referralDTO, RequestDTO requestDTO);

    Page<Referral> getAllReferrals(Pageable pageable);

    Page<Referral> getAllReferrals(Specification<Referral> spec, Pageable pageable);

	ResponseEntity<ReferralPageDTO> getReferrals(ReferralSearchDTO referralSearchDTO);
	
	List<ReferralDTO> convertReferralsToReferralDTOs(List<Referral> referrals, ReferralConvertCriteriaDTO convertCriteria);

	ReferralDTO getReferralDTOById(Integer referralId);







}





