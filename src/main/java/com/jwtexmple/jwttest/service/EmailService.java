package com.jwtexmple.jwttest.service;
import com.jwtexmple.jwttest.dao.MailRepository;
import com.jwtexmple.jwttest.entity.EmailMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.util.Date;
import java.util.List;


@Service
public class EmailService {
    @Autowired
    private final JavaMailSender emailSender;
    @Autowired
    MailRepository mailRepository;

    public EmailService(JavaMailSender emailSender) {
        this.emailSender = emailSender;
    }

    public EmailMessage sendEmail(EmailMessage mail) {
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(mail.getDestinaire());
        msg.setFrom("maalejomayma4@gmail.com");
        msg.setSubject(mail.getObject());
        msg.setText(mail.getMessage());
        msg.setSentDate(mail.getDate());
        this.emailSender.send(msg);
        return mailRepository.save(mail);
    }
    public List<EmailMessage> getAllMails(){
        return (List<EmailMessage>) this.mailRepository.findAll();
    }


//    public void sendEmail(String to, String subject, String message) {
//        SimpleMailMessage messageSender = new SimpleMailMessage();
//        messageSender.setFrom("maalejomayma4@gmail.com");
//        messageSender.setTo(to);
//        messageSender.setSubject(subject);
//        messageSender.setText(message);
//        this.emailSender.send(messageSender);
//    }

   /* public void sendMessageWithAttachment(String to, String subject, String text, String pathToAttachment) throws MessagingException {
        MimeMessage message = emailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);
        helper.setFrom("maalejomayma4@gmail.com");
        helper.setTo(to);
        helper.setSubject(subject);
        helper.setText(text);
        FileSystemResource file = new FileSystemResource(new File(pathToAttachment));
        helper.addAttachment("Invoice", file);
        emailSender.send(message);
    }
   public void forgetMail(String to,String subject ,String password) throws MessagingException {
       MimeMessage message = emailSender.createMimeMessage();
       MimeMessageHelper helper = new MimeMessageHelper(message,true);
       helper.setFrom("maalejomayma4@gmail.com");
       helper.setTo(to);
       helper.setSubject(subject);
       String htmlMsg =
               "<p><b>Your Login details for suivi Management System</b><br><b>Email: </b> "
                       + to + " <br><b>Password: </b> " + password +
                       "<br><a href=\"http://localhost:4200/\">Click here to login</a></p>";
       message.setContent(htmlMsg,"text/html");
       emailSender.send(message);
   }*/
   public void sendPasswordResetEmail(String to, String token) {
       SimpleMailMessage message = new SimpleMailMessage();
       message.setTo(to);
       message.setSubject("Password reset request");
       message.setText("Click the link to reset your password: http://localhost:4200/forgotpassword/" + token);
       emailSender.send(message);
   }
}

