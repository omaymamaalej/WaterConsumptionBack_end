package com.jwtexmple.jwttest.service;

import com.jwtexmple.jwttest.dao.RoleDao;
import com.jwtexmple.jwttest.dao.UserDao;
import com.jwtexmple.jwttest.entity.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import javax.transaction.Transactional;

@Service
public class RoleService {
    @Autowired
    private RoleDao roleDao;
    @Autowired
    private UserDao userDao;
    public Role createNewRole(Role role){
        return    roleDao.save(role);

    }


}
