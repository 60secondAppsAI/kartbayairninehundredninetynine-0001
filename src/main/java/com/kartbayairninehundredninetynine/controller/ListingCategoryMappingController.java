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

import com.kartbayairninehundredninetynine.domain.ListingCategoryMapping;
import com.kartbayairninehundredninetynine.dto.ListingCategoryMappingDTO;
import com.kartbayairninehundredninetynine.dto.ListingCategoryMappingSearchDTO;
import com.kartbayairninehundredninetynine.dto.ListingCategoryMappingPageDTO;
import com.kartbayairninehundredninetynine.service.ListingCategoryMappingService;
import com.kartbayairninehundredninetynine.dto.common.RequestDTO;
import com.kartbayairninehundredninetynine.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/listingCategoryMapping")
@RestController
public class ListingCategoryMappingController {

	private final static Logger logger = LoggerFactory.getLogger(ListingCategoryMappingController.class);

	@Autowired
	ListingCategoryMappingService listingCategoryMappingService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<ListingCategoryMapping> getAll() {

		List<ListingCategoryMapping> listingCategoryMappings = listingCategoryMappingService.findAll();
		
		return listingCategoryMappings;	
	}

	@GetMapping(value = "/{listingCategoryMappingId}")
	@ResponseBody
	public ListingCategoryMappingDTO getListingCategoryMapping(@PathVariable Integer listingCategoryMappingId) {
		
		return (listingCategoryMappingService.getListingCategoryMappingDTOById(listingCategoryMappingId));
	}

 	@RequestMapping(value = "/addListingCategoryMapping", method = RequestMethod.POST)
	public ResponseEntity<?> addListingCategoryMapping(@RequestBody ListingCategoryMappingDTO listingCategoryMappingDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = listingCategoryMappingService.addListingCategoryMapping(listingCategoryMappingDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/listingCategoryMappings")
	public ResponseEntity<ListingCategoryMappingPageDTO> getListingCategoryMappings(ListingCategoryMappingSearchDTO listingCategoryMappingSearchDTO) {
 
		return listingCategoryMappingService.getListingCategoryMappings(listingCategoryMappingSearchDTO);
	}	

	@RequestMapping(value = "/updateListingCategoryMapping", method = RequestMethod.POST)
	public ResponseEntity<?> updateListingCategoryMapping(@RequestBody ListingCategoryMappingDTO listingCategoryMappingDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = listingCategoryMappingService.updateListingCategoryMapping(listingCategoryMappingDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
