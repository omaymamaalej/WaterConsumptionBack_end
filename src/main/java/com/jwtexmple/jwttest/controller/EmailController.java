package com.jwtexmple.jwttest.controller;

import com.jwtexmple.jwttest.entity.EmailMessage;
import com.jwtexmple.jwttest.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins="http://localhost:8080")
@RestController
public class EmailController {
 @Autowired
    EmailService emailService;
  @PostMapping("/sendmail")
    public EmailMessage sendMail (@RequestBody EmailMessage mail){
      return emailService.sendEmail(mail);
  }
  @GetMapping("/getMails")
    public List<EmailMessage> getMails(){
      return emailService.getAllMails();
  }
//        private  final   EmailService emailService;
//
//        public EmailController(EmailService emailService) {
//                this.emailService = emailService;
//        }

//        @PostMapping("/send-email")
//        public ResponseEntity sendEmail(@RequestBody EmailMessage emailMessage) {
//                this.emailService.sendEmail(emailMessage.getTo(), emailMessage.getSubject(), emailMessage.getMessage());
//                return ResponseEntity.ok("Success");
//        }
//}
}