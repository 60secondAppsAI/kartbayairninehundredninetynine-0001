package com.kartbayairninehundredninetynine.dao;

import java.util.List;

import com.kartbayairninehundredninetynine.dao.GenericDAO;
import com.kartbayairninehundredninetynine.domain.HostVerification;





public interface HostVerificationDAO extends GenericDAO<HostVerification, Integer> {
  
	List<HostVerification> findAll();
	






}


