package com.jwtexmple.jwttest.entity;


import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

@Entity
public class Capteur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  long id;
    private  String nomCapteur;
    private String modeleCapteur;
    @JsonFormat(pattern="yyyy-MM-dd")
    private Date date_expiration;
    private String etatCapteur;
@OneToOne()
@JoinColumn(name = "organisme_id")
private Organisme organisme;



    public Capteur(long id, String nomCapteur, String modeleCapteur, Date date_expiration, String etatCapteur,
                   Organisme organisme, Organisme organisme1) {
        this.id = id;
        this.nomCapteur = nomCapteur;
        this.modeleCapteur = modeleCapteur;
        this.date_expiration = date_expiration;
        this.etatCapteur = etatCapteur;
        this.organisme = organisme;
        this.organisme = organisme1;

    }



    public Organisme getOrganisme() {
        return organisme;
    }

    public void setOrganisme(Organisme organisme) {
        this.organisme = organisme;
    }

    public Capteur() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNomCapteur() {
        return nomCapteur;
    }

    public void setNomCapteur(String nomCapteur) {
        this.nomCapteur = nomCapteur;
    }

    public String getModeleCapteur() {
        return modeleCapteur;
    }

    public void setModeleCapteur(String modeleCapteur) {
        this.modeleCapteur = modeleCapteur;
    }

    public Date getDate_expiration() {
        return date_expiration;
    }

    public void setDate_expiration(Date date_expiration) {
        this.date_expiration = date_expiration;
    }

    public String getEtatCapteur() {
        return etatCapteur;
    }

    public void setEtatCapteur(String etatCapteur) {
        this.etatCapteur = etatCapteur;
    }
}
