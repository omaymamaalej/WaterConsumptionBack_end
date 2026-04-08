package com.jwtexmple.jwttest.controller;

import com.jwtexmple.jwttest.dto.PasswordDto;
import com.jwtexmple.jwttest.entity.ResetPasswordRequest;
import com.jwtexmple.jwttest.entity.User;
import com.jwtexmple.jwttest.service.PasswordDtoService;
import com.jwtexmple.jwttest.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "*")
@RestController
public class RessetPasswordController {
    private final PasswordDtoService passwordResetTokenService;
    private final UserService userService;

    public RessetPasswordController(PasswordDtoService passwordResetTokenService, UserService userService) {
        this.passwordResetTokenService = passwordResetTokenService;
        this.userService = userService;
    }
    @PostMapping(path ="/forgotpassword")
    public ResponseEntity<String> resetPassword(@RequestBody ResetPasswordRequest resetPasswordRequest) {
        if (!passwordResetTokenService.isValidToken(resetPasswordRequest.getToken())) {
            return ResponseEntity.badRequest().body("Invalid or expired token");
        }

        User user = userService.getUserByEmail(resetPasswordRequest.getEmail());
        if (user == null) {
            return ResponseEntity.badRequest().body("User not found");
        }

        user.setUserPassword(resetPasswordRequest.getPassword());
        userService.updateUser(user);

        return ResponseEntity.ok("Password reset successful");
    }
}

