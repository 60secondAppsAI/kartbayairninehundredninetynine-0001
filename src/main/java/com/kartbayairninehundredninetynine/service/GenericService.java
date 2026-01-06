package com.kartbayairninehundredninetynine.service;

import com.kartbayairninehundredninetynine.dao.GenericDAO;

public interface GenericService<T, ID> {

    abstract GenericDAO<T, ID> getDAO();

    T getById(Integer id) ;

}