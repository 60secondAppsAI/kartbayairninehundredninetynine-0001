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

import com.kartbayairninehundredninetynine.domain.CommunityFeature;
import com.kartbayairninehundredninetynine.dto.CommunityFeatureDTO;
import com.kartbayairninehundredninetynine.dto.CommunityFeatureSearchDTO;
import com.kartbayairninehundredninetynine.dto.CommunityFeaturePageDTO;
import com.kartbayairninehundredninetynine.service.CommunityFeatureService;
import com.kartbayairninehundredninetynine.dto.common.RequestDTO;
import com.kartbayairninehundredninetynine.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/communityFeature")
@RestController
public class CommunityFeatureController {

	private final static Logger logger = LoggerFactory.getLogger(CommunityFeatureController.class);

	@Autowired
	CommunityFeatureService communityFeatureService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<CommunityFeature> getAll() {

		List<CommunityFeature> communityFeatures = communityFeatureService.findAll();
		
		return communityFeatures;	
	}

	@GetMapping(value = "/{communityFeatureId}")
	@ResponseBody
	public CommunityFeatureDTO getCommunityFeature(@PathVariable Integer communityFeatureId) {
		
		return (communityFeatureService.getCommunityFeatureDTOById(communityFeatureId));
	}

 	@RequestMapping(value = "/addCommunityFeature", method = RequestMethod.POST)
	public ResponseEntity<?> addCommunityFeature(@RequestBody CommunityFeatureDTO communityFeatureDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = communityFeatureService.addCommunityFeature(communityFeatureDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/communityFeatures")
	public ResponseEntity<CommunityFeaturePageDTO> getCommunityFeatures(CommunityFeatureSearchDTO communityFeatureSearchDTO) {
 
		return communityFeatureService.getCommunityFeatures(communityFeatureSearchDTO);
	}	

	@RequestMapping(value = "/updateCommunityFeature", method = RequestMethod.POST)
	public ResponseEntity<?> updateCommunityFeature(@RequestBody CommunityFeatureDTO communityFeatureDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = communityFeatureService.updateCommunityFeature(communityFeatureDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
