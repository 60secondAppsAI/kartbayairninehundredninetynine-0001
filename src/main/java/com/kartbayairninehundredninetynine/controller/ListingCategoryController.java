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

import com.kartbayairninehundredninetynine.domain.ListingCategory;
import com.kartbayairninehundredninetynine.dto.ListingCategoryDTO;
import com.kartbayairninehundredninetynine.dto.ListingCategorySearchDTO;
import com.kartbayairninehundredninetynine.dto.ListingCategoryPageDTO;
import com.kartbayairninehundredninetynine.service.ListingCategoryService;
import com.kartbayairninehundredninetynine.dto.common.RequestDTO;
import com.kartbayairninehundredninetynine.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/listingCategory")
@RestController
public class ListingCategoryController {

	private final static Logger logger = LoggerFactory.getLogger(ListingCategoryController.class);

	@Autowired
	ListingCategoryService listingCategoryService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<ListingCategory> getAll() {

		List<ListingCategory> listingCategorys = listingCategoryService.findAll();
		
		return listingCategorys;	
	}

	@GetMapping(value = "/{listingCategoryId}")
	@ResponseBody
	public ListingCategoryDTO getListingCategory(@PathVariable Integer listingCategoryId) {
		
		return (listingCategoryService.getListingCategoryDTOById(listingCategoryId));
	}

 	@RequestMapping(value = "/addListingCategory", method = RequestMethod.POST)
	public ResponseEntity<?> addListingCategory(@RequestBody ListingCategoryDTO listingCategoryDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = listingCategoryService.addListingCategory(listingCategoryDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/listingCategorys")
	public ResponseEntity<ListingCategoryPageDTO> getListingCategorys(ListingCategorySearchDTO listingCategorySearchDTO) {
 
		return listingCategoryService.getListingCategorys(listingCategorySearchDTO);
	}	

	@RequestMapping(value = "/updateListingCategory", method = RequestMethod.POST)
	public ResponseEntity<?> updateListingCategory(@RequestBody ListingCategoryDTO listingCategoryDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = listingCategoryService.updateListingCategory(listingCategoryDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
