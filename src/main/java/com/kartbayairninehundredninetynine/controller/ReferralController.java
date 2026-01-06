package com.kartbayairninehundredninetynine.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.kartbayairninehundredninetynine.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.kartbayairninehundredninetynine.domain.Referral;
import com.kartbayairninehundredninetynine.dto.ReferralDTO;
import com.kartbayairninehundredninetynine.dto.ReferralSearchDTO;
import com.kartbayairninehundredninetynine.dto.ReferralPageDTO;
import com.kartbayairninehundredninetynine.service.ReferralService;
import com.kartbayairninehundredninetynine.dto.common.RequestDTO;
import com.kartbayairninehundredninetynine.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/referral")
@RestController
public class ReferralController {

	private final static Logger logger = LoggerFactory.getLogger(ReferralController.class);

	@Autowired
	ReferralService referralService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Referral> getAll() {

		List<Referral> referrals = referralService.findAll();
		
		return referrals;	
	}

	@GetMapping(value = "/{referralId}")
	@ResponseBody
	public ReferralDTO getReferral(@PathVariable Integer referralId) {
		
		return (referralService.getReferralDTOById(referralId));
	}

 	@RequestMapping(value = "/addReferral", method = RequestMethod.POST)
	public ResponseEntity<?> addReferral(@RequestBody ReferralDTO referralDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = referralService.addReferral(referralDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/referrals")
	public ResponseEntity<ReferralPageDTO> getReferrals(ReferralSearchDTO referralSearchDTO) {
 
		return referralService.getReferrals(referralSearchDTO);
	}	

	@RequestMapping(value = "/updateReferral", method = RequestMethod.POST)
	public ResponseEntity<?> updateReferral(@RequestBody ReferralDTO referralDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = referralService.updateReferral(referralDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
