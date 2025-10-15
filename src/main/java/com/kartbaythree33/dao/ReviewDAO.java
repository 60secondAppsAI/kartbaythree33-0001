package com.kartbaythree33.dao;

import java.util.List;
import java.util.Date;

import com.kartbaythree33.dao.GenericDAO;
import com.kartbaythree33.domain.Review;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface ReviewDAO extends GenericDAO<Review, Integer> {
  
	List<Review> findAll();
	


}

