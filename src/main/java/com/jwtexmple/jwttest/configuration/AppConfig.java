package com.jwtexmple.jwttest.configuration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;

import com.jwtexmple.jwttest.service.ConsommationService;

@Configuration
@EnableScheduling
public class AppConfig {
	  @Autowired
	    private ConsommationService consommationService ; 
	  //@Scheduled(fixedRate = 60 * 60 * 1000)
	    @Scheduled(cron = "0 0 4 * * *") // exécuter toutes les heures (3600000 ms)
	    public void verifierConsommationTousLesJours() {
	    	consommationService.verifierConsommation();
	    }

}
