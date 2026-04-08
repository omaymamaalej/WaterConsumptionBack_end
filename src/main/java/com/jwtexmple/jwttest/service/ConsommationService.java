package com.jwtexmple.jwttest.service;

import com.jwtexmple.jwttest.configuration.SmsSender;
import com.jwtexmple.jwttest.dao.ConsommationDao;
import com.jwtexmple.jwttest.dao.UserDao;
import com.jwtexmple.jwttest.entity.Consommation;
import com.jwtexmple.jwttest.entity.SmsRequest;
import com.jwtexmple.jwttest.entity.User;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConsommationService {
	private final SmsSender smsSender;
    private final UserDao userDao;
  @Autowired
    private ConsommationDao consommationDao;


  @Autowired
  private JavaMailSender mailSender;
  @Autowired
  
  public ConsommationService(@Qualifier("twilio") TwilioSmsSender smsSender, UserDao userDao) {
      this.smsSender = smsSender;
      this.userDao = userDao;
  }
  
  public void sendAutomaticSms(User user) {
      smsSender.sendAutomaticSms(user);
  }

  
 
  public void verifierConsommation() {
      List<Consommation> consommations = (List<Consommation>) consommationDao.findAll();
       
      for (Consommation consommation : consommations) {
          if (consommation.getQuantite_consommation() > 500) {
              envoyerMail(consommation.getCapteur().getOrganisme().getUser());
              sendAutomaticSms(consommation.getCapteur().getOrganisme().getUser());
             
          }
      }
  }  
  private void envoyerMail(User user) {
	  SimpleMailMessage mail = new SimpleMailMessage();
      mail.setTo(user.getEmail());
      mail.setSubject("Consommation d'eau élevée");
      mail.setText("Bonjour " + user.getUserName() + ",\n\nVotre consommation d'eau a dépassé 500 m3. Veuillez prendre les mesures nécessaires pour réduire votre consommation.\n\nCordialement,\nL'équipe de gestion de l'eau.");
      mailSender.send(mail);
  }
  

    public Consommation addConsommation(Consommation consommation) {

        return consommationDao.save(consommation);
    }


    public List<Consommation> getConsommations() {
        return (List<Consommation>) consommationDao.findAll();
    }


    public Consommation getconsommationdaoByid(Long id) {

        return consommationDao.findById(id).get();
    }

    

    public Consommation updateConsommation(Long id, Consommation consommation) {
        Consommation consommation1 = consommationDao.findById(id).get();
        consommation1.setCode_consommation(consommation.getCode_consommation());
        consommation1.setDate_prelevement(consommation.getDate_prelevement());
        consommation1.setIndex_prec(consommation.getIndex_prec());
        consommation1.setIndex_suiv(consommation.getIndex_suiv());
        consommation1.setAlerte(consommation.getAlerte());
        consommation1.setCapteur(consommation.getCapteur());
        return consommationDao.save(consommation1);
    }
    public void deleteConsommation(Long id) {
        consommationDao.deleteById(id);
    }

}
