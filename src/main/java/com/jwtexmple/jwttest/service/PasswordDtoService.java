package com.jwtexmple.jwttest.service;

import com.jwtexmple.jwttest.dao.PasswordResetTokenRepository;
import com.jwtexmple.jwttest.dto.PasswordDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class PasswordDtoService {
@Autowired
        private final PasswordResetTokenRepository passwordResetTokenRepository;

        public PasswordDtoService(PasswordResetTokenRepository passwordResetTokenRepository) {
            this.passwordResetTokenRepository = passwordResetTokenRepository;
        }

        public boolean isValidToken(String token) {
            Optional<PasswordDto> passwordResetToken = passwordResetTokenRepository.findByToken(token);
            if (passwordResetToken.isPresent()) {
                if (passwordResetToken.get().getExpiryDate().isBefore(LocalDateTime.now())) {
                    passwordResetTokenRepository.delete(passwordResetToken.get());
                    return false;
                }
                return true;
            }
            return false;
        }
    }

