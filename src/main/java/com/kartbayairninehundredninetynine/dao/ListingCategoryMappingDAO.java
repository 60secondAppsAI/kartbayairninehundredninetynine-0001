package com.kartbayairninehundredninetynine.dao;

import java.util.List;

import com.kartbayairninehundredninetynine.dao.GenericDAO;
import com.kartbayairninehundredninetynine.domain.ListingCategoryMapping;





public interface ListingCategoryMappingDAO extends GenericDAO<ListingCategoryMapping, Integer> {
  
	List<ListingCategoryMapping> findAll();
	






}


