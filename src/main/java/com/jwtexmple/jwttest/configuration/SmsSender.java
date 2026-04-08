package com.jwtexmple.jwttest.configuration;

import com.jwtexmple.jwttest.entity.SmsRequest;
import com.jwtexmple.jwttest.entity.User;

import java.util.List;

public interface SmsSender {
    void sendSms(SmsRequest smsRequest);
    void sendAutomaticSms(User user);
    // or maybe void sendSms(String phoneNumber, String message);
}