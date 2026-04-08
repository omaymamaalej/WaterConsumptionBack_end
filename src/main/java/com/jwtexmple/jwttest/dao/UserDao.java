package com.jwtexmple.jwttest.dao;

import com.jwtexmple.jwttest.entity.Role;
import com.jwtexmple.jwttest.entity.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.Optional;

@Repository
public interface UserDao extends CrudRepository<User,Long> {
    Optional<User> findByUserName(String username);
    User findByActivationkey(String activationKey);
    User findByEmail(@Param("email") String email);


}
