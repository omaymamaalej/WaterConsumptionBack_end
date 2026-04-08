package com.jwtexmple.jwttest.service;

import com.jwtexmple.jwttest.configuration.SmsSender;
import com.jwtexmple.jwttest.dao.UserDao;
import com.jwtexmple.jwttest.entity.SmsRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class SmsService {
    private final SmsSender smsSender;
    private final UserDao userDao;


    @Autowired
    public SmsService(@Qualifier("twilio") TwilioSmsSender smsSender, UserDao userDao) {
        this.smsSender = smsSender;
        this.userDao = userDao;
    }

    public void sendSms(SmsRequest smsRequest) {
        smsSender.sendSms(smsRequest);
    }
    /*
      public void sendSms(SmsRequest smsRequest) {
      users =

        smsSender.sendSms(smsRequest);
    }

     */
}
