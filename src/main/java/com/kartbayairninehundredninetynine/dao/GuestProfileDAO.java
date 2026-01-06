package com.kartbayairninehundredninetynine.dao;

import java.util.List;

import com.kartbayairninehundredninetynine.dao.GenericDAO;
import com.kartbayairninehundredninetynine.domain.GuestProfile;





public interface GuestProfileDAO extends GenericDAO<GuestProfile, Integer> {
  
	List<GuestProfile> findAll();
	






}


