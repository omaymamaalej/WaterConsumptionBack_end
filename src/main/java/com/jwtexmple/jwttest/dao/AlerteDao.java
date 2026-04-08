package com.jwtexmple.jwttest.dao;

import com.jwtexmple.jwttest.entity.Alerte;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AlerteDao extends CrudRepository<Alerte,Integer> {
}
