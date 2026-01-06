package com.kartbayairninehundredninetynine.dao;

import java.util.List;

import com.kartbayairninehundredninetynine.dao.GenericDAO;
import com.kartbayairninehundredninetynine.domain.Location;





public interface LocationDAO extends GenericDAO<Location, Integer> {
  
	List<Location> findAll();
	






}


