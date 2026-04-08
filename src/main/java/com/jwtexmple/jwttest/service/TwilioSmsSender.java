package com.jwtexmple.jwttest.service;

import com.jwtexmple.jwttest.configuration.SmsSender;
import com.jwtexmple.jwttest.configuration.TwilioConfiguration;
import com.jwtexmple.jwttest.entity.SmsRequest;
import com.jwtexmple.jwttest.entity.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.twilio.type.PhoneNumber;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.rest.api.v2010.account.MessageCreator;

import java.util.List;

@Service("twilio")
public class TwilioSmsSender implements SmsSender {
    private static final Logger LOGGER = LoggerFactory.getLogger(TwilioSmsSender.class);

    private final TwilioConfiguration twilioConfiguration;

    @Autowired
    public TwilioSmsSender(TwilioConfiguration twilioConfiguration) {

        this.twilioConfiguration = twilioConfiguration;
    }

    @Override
    public void sendSms(SmsRequest smsRequest) {
        if (isPhoneNumberValid(smsRequest.getPhoneNumber())) {
            PhoneNumber to = new PhoneNumber(smsRequest.getPhoneNumber());
            PhoneNumber from = new PhoneNumber(twilioConfiguration.getTrialNumber());
            String message = smsRequest.getMessage();
            MessageCreator creator = Message.creator(to, from, message);
            creator.create();
            LOGGER.info("Send sms {}", smsRequest);
        } else {
            throw new IllegalArgumentException(
                    "Phone number [" + smsRequest.getPhoneNumber() + "] is not a valid number"
            );
        }

    }

    private boolean isPhoneNumberValid(String phoneNumber) {
        // TODO: Implement phone number validator
        return true;
    }

	@Override
	public void sendAutomaticSms(User user) {
		if (isPhoneNumberValid(user.getUserNumero())) {
            PhoneNumber to = new PhoneNumber(user.getUserNumero());
            PhoneNumber from = new PhoneNumber(twilioConfiguration.getTrialNumber());
            String message = "Votre consommation est supérieure à 500 m3.Veuillez prendre les mesures nécessaires pour réduire votre consommation.\\\\nL'équipe de gestion de l'eau";
            MessageCreator creator = Message.creator(to, from, message);
            creator.create();
            LOGGER.info("Send sms {}", user);
        } else {
            throw new IllegalArgumentException(
                    "Phone number [" + user.getUserNumero() + "] is not a valid number"
            );
        }
		
	}

	



}
