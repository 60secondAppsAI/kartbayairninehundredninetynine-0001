package com.kartbayairninehundredninetynine.dao;

import java.util.List;

import com.kartbayairninehundredninetynine.dao.GenericDAO;
import com.kartbayairninehundredninetynine.domain.TicketResponse;





public interface TicketResponseDAO extends GenericDAO<TicketResponse, Integer> {
  
	List<TicketResponse> findAll();
	






}


