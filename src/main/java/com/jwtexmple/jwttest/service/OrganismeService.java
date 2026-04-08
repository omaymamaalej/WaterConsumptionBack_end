package com.jwtexmple.jwttest.service;

import com.jwtexmple.jwttest.dao.CapteurDao;
import com.jwtexmple.jwttest.dao.OrganismeDao;
import com.jwtexmple.jwttest.entity.Capteur;
import com.jwtexmple.jwttest.entity.Facture;
import com.jwtexmple.jwttest.entity.Organisme;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class OrganismeService {
    @Autowired
    OrganismeDao organismeDao;
    @Autowired
    private CapteurDao capteurDao;

    public Organisme addorganisme(Organisme organisme) {
        return organismeDao.save(organisme);
    }


    public List<Organisme> getOrganisme() {
        return (List<Organisme>) organismeDao.findAll();
    }


    public Organisme getOrganismeByid(Long id) {
        return organismeDao.findById(id).get();
    }


    public Organisme updateOrganisme(Long id, Organisme organisme) {
        Organisme organisme1 = organismeDao.findById(id).get();
        organisme1.setNom_organisme(organisme.getNom_organisme());
        organisme1.setSiren(organisme.getSiren());
        organisme1.setSecteur_activite(organisme.getSecteur_activite());
        organisme1.setUser(organisme.getUser());
        return organismeDao.save(organisme1);
    }


    public void deleteOrganisme(Long id) {
        Capteur capteur = capteurDao.findOrganismeByCapteur(id);
        if (capteur == null) {
            organismeDao.deleteById(id);
        }
        capteurDao.deleteById(capteur.getId());
        organismeDao.deleteById(id);
    }
}
