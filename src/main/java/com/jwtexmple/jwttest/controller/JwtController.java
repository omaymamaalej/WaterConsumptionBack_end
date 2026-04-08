package com.jwtexmple.jwttest.controller;

import com.jwtexmple.jwttest.entity.JwtRequest;
import com.jwtexmple.jwttest.entity.JwtResponse;
import com.jwtexmple.jwttest.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "")
public class JwtController {
    @Autowired
    private JwtService jwtService;

@PostMapping({"/authenticate"})
    public JwtResponse createJwtToken(@RequestBody JwtRequest jwtRequest)throws Exception{
return jwtService.createJwtToken(jwtRequest);
    }
}
