package com.kartbaythree33.dao;

import java.util.List;
import java.util.Date;

import com.kartbaythree33.dao.GenericDAO;
import com.kartbaythree33.domain.CategoryAssignment;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface CategoryAssignmentDAO extends GenericDAO<CategoryAssignment, Integer> {
  
	List<CategoryAssignment> findAll();
	


}

