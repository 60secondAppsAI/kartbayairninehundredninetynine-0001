package com.kartbayairninehundredninetynine.dao;

import java.util.List;

import com.kartbayairninehundredninetynine.dao.GenericDAO;
import com.kartbayairninehundredninetynine.domain.Image;





public interface ImageDAO extends GenericDAO<Image, Integer> {
  
	List<Image> findAll();
	






}


