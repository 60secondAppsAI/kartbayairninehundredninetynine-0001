package com.kartbayairninehundredninetynine.dao;

import java.util.List;

import com.kartbayairninehundredninetynine.dao.GenericDAO;
import com.kartbayairninehundredninetynine.domain.Inquiry;





public interface InquiryDAO extends GenericDAO<Inquiry, Integer> {
  
	List<Inquiry> findAll();
	






}


