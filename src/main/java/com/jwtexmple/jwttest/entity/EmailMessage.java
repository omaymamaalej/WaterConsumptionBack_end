package com.jwtexmple.jwttest.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import java.util.Date;

@Entity
public class EmailMessage {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String destinaire;
    private String object;
    private String message;
    private Date date = new Date();

    public EmailMessage() {
    }

    public EmailMessage(Long id, String destinaire, String object, String message, Date date) {
        this.id = id;
        this.destinaire = destinaire;
        this.object = object;
        this.message = message;
        this.date = date;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDestinaire() {
        return destinaire;
    }

    public void setDestinaire(String destinaire) {
        this.destinaire = destinaire;
    }

    public String getObject() {
        return object;
    }

    public void setObject(String object) {
        this.object = object;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }
}
