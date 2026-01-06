package com.kartbayairninehundredninetynine.dao;

import java.util.List;

import com.kartbayairninehundredninetynine.dao.GenericDAO;
import com.kartbayairninehundredninetynine.domain.Referral;





public interface ReferralDAO extends GenericDAO<Referral, Integer> {
  
	List<Referral> findAll();
	






}


