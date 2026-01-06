package com.kartbayairninehundredninetynine.dao;

import java.util.List;

import com.kartbayairninehundredninetynine.dao.GenericDAO;
import com.kartbayairninehundredninetynine.domain.ListingCategory;





public interface ListingCategoryDAO extends GenericDAO<ListingCategory, Integer> {
  
	List<ListingCategory> findAll();
	






}


