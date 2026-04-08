package com.jwtexmple.jwttest.service;

import com.jwtexmple.jwttest.dao.CapteurDao;
import com.jwtexmple.jwttest.dao.ConsommationDao;
import com.jwtexmple.jwttest.entity.Capteur;
import com.jwtexmple.jwttest.entity.Consommation;
import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CapteurService {
    @Autowired
    private CapteurDao capteurDao;
    @Autowired
    private ConsommationDao consommationDao;

    public Capteur addCapteur(Capteur capteur) {
        return capteurDao.save(capteur);
    }


    public List<Capteur> getCapteur() {
        return (List<Capteur>) capteurDao.findAll();
    }


    public Capteur getCapteurByid(Long id) {
        return capteurDao.findById(id).get();
    }


    public Capteur updateCapteur(Long id, Capteur capteur) {
        Capteur capteur1 = capteurDao.findById(id).get();
        capteur1.setEtatCapteur(capteur.getEtatCapteur());
        capteur1.setModeleCapteur(capteur.getModeleCapteur());
        capteur1.setNomCapteur(capteur.getNomCapteur());
        capteur1.setDate_expiration(capteur.getDate_expiration());
        capteur1.setOrganisme(capteur.getOrganisme());
        return capteurDao.save(capteur1);
    }


    public void deleteCapteur(Long id) {
    Consommation consommation= consommationDao.findConsommationByCapteur(id);
    if(consommation==null){
        capteurDao.deleteById(id);
    }
     consommationDao.deleteById(consommation.getCode_consommation());
    capteurDao.deleteById(id);
    }
}
