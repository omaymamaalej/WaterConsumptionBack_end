package com.jwtexmple.jwttest.controller;

import com.jwtexmple.jwttest.entity.SmsRequest;
import com.jwtexmple.jwttest.service.SmsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
@CrossOrigin(origins = "http://localhost:8080")
@RestController
@RequestMapping("/api/v1/sms")
public class SmsController {
    private final SmsService smsService;

    @Autowired
    public SmsController(SmsService smsService) {
        this.smsService = smsService;
    }

    @PostMapping("/Sendsms")
    public void sendSms(@Valid @RequestBody SmsRequest smsRequest) {

        smsService.sendSms(smsRequest);
    }
}


