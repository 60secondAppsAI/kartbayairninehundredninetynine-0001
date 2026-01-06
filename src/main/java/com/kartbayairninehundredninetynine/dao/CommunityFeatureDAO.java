package com.kartbayairninehundredninetynine.dao;

import java.util.List;

import com.kartbayairninehundredninetynine.dao.GenericDAO;
import com.kartbayairninehundredninetynine.domain.CommunityFeature;





public interface CommunityFeatureDAO extends GenericDAO<CommunityFeature, Integer> {
  
	List<CommunityFeature> findAll();
	






}


