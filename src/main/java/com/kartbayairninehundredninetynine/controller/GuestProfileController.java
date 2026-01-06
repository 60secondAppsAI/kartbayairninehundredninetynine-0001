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

import com.kartbayairninehundredninetynine.domain.GuestProfile;
import com.kartbayairninehundredninetynine.dto.GuestProfileDTO;
import com.kartbayairninehundredninetynine.dto.GuestProfileSearchDTO;
import com.kartbayairninehundredninetynine.dto.GuestProfilePageDTO;
import com.kartbayairninehundredninetynine.service.GuestProfileService;
import com.kartbayairninehundredninetynine.dto.common.RequestDTO;
import com.kartbayairninehundredninetynine.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/guestProfile")
@RestController
public class GuestProfileController {

	private final static Logger logger = LoggerFactory.getLogger(GuestProfileController.class);

	@Autowired
	GuestProfileService guestProfileService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<GuestProfile> getAll() {

		List<GuestProfile> guestProfiles = guestProfileService.findAll();
		
		return guestProfiles;	
	}

	@GetMapping(value = "/{guestProfileId}")
	@ResponseBody
	public GuestProfileDTO getGuestProfile(@PathVariable Integer guestProfileId) {
		
		return (guestProfileService.getGuestProfileDTOById(guestProfileId));
	}

 	@RequestMapping(value = "/addGuestProfile", method = RequestMethod.POST)
	public ResponseEntity<?> addGuestProfile(@RequestBody GuestProfileDTO guestProfileDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = guestProfileService.addGuestProfile(guestProfileDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/guestProfiles")
	public ResponseEntity<GuestProfilePageDTO> getGuestProfiles(GuestProfileSearchDTO guestProfileSearchDTO) {
 
		return guestProfileService.getGuestProfiles(guestProfileSearchDTO);
	}	

	@RequestMapping(value = "/updateGuestProfile", method = RequestMethod.POST)
	public ResponseEntity<?> updateGuestProfile(@RequestBody GuestProfileDTO guestProfileDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = guestProfileService.updateGuestProfile(guestProfileDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
