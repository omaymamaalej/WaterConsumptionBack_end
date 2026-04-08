package com.jwtexmple.jwttest.dao;

import com.jwtexmple.jwttest.dto.PasswordDto;
import com.jwtexmple.jwttest.entity.Organisme;
import com.jwtexmple.jwttest.entity.User;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface PasswordResetTokenRepository extends CrudRepository<PasswordDto,String> {
    Optional<PasswordDto> findByToken(String token);
}
