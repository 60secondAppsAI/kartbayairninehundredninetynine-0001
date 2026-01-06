package com.kartbayairninehundredninetynine.dao;

import java.util.List;

import com.kartbayairninehundredninetynine.dao.GenericDAO;
import com.kartbayairninehundredninetynine.domain.Availability;





public interface AvailabilityDAO extends GenericDAO<Availability, Integer> {
  
	List<Availability> findAll();
	






}


