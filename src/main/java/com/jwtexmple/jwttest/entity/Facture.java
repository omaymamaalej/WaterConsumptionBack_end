package com.jwtexmple.jwttest.entity;



import javax.persistence.*;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Collection;
import java.util.Date;

@Entity
public class Facture {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long numero_facture;
 @JsonFormat(pattern="yyyy-MM-dd")
private Date date;
private double ancienne_valeur ;

private double nouvelle_valeur;
private long tarif;
    @OneToOne()
    @JoinColumn(name = "consommation_id")
    private Consommation consommation;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @PrePersist
    public void calculateAncienne_Valeur() {
        if (consommation.getQuantite_consommation() > 1 && consommation.getQuantite_consommation() <= 20) {

            this.ancienne_valeur = consommation.getQuantite_consommation() * 200;
            this.nouvelle_valeur = this.ancienne_valeur;
            this.tarif = 200;

        } else if (consommation.getQuantite_consommation() >= 21 && consommation.getQuantite_consommation() <= 40) {
            this.ancienne_valeur = consommation.getQuantite_consommation() * 665;
            this.nouvelle_valeur = this.ancienne_valeur;
            this.tarif = 665;

        } else if (consommation.getQuantite_consommation() >= 41 && consommation.getQuantite_consommation() <= 70) {
            this.ancienne_valeur = consommation.getQuantite_consommation() * 930;
            this.nouvelle_valeur = this.ancienne_valeur;
            this.tarif = 930;

        } else if (consommation.getQuantite_consommation() >= 71 && consommation.getQuantite_consommation() <= 100) {
            this.nouvelle_valeur = this.ancienne_valeur;
            this.ancienne_valeur = consommation.getQuantite_consommation() * 1310;
            this.nouvelle_valeur = this.ancienne_valeur;
            this.tarif = 1310;

        }else if (consommation.getQuantite_consommation() >= 101 && consommation.getQuantite_consommation() <= 150) {
            this.nouvelle_valeur = this.ancienne_valeur;
            this.ancienne_valeur = consommation.getQuantite_consommation() * 1540;
            this.nouvelle_valeur = this.ancienne_valeur;
            this.tarif = 1540;

        }else if (consommation.getQuantite_consommation() >= 101 && consommation.getQuantite_consommation() <= 150) {
            this.nouvelle_valeur = this.ancienne_valeur;
            this.ancienne_valeur = consommation.getQuantite_consommation() * 1540;
            this.nouvelle_valeur = this.ancienne_valeur;
            this.tarif = 1540;

        }else if (consommation.getQuantite_consommation() >= 151) {
            this.nouvelle_valeur = this.ancienne_valeur;
            this.ancienne_valeur = consommation.getQuantite_consommation() * 1990;
            this.nouvelle_valeur = this.ancienne_valeur;
            this.tarif = 19990;

        }

    }
    public Facture(Long numero_facture, Date date, Integer ancienne_valeur, Integer nouvelle_valeur,
                   Consommation consommation,long tarif,User user) {
        this.numero_facture = numero_facture;
        this.date = date;
        this.ancienne_valeur = ancienne_valeur;
        this.nouvelle_valeur = nouvelle_valeur;
        this.consommation = consommation;
        this.tarif = tarif;
        this.user = user;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }


    public Long getNumero_facture() {
        return numero_facture;
    }

    public void setNumero_facture(Long numero_facture) {
        this.numero_facture = numero_facture;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public double getAncienne_valeur() {
        return ancienne_valeur;
    }

    public void setAncienne_valeur(double ancienne_valeur) {
        this.ancienne_valeur = ancienne_valeur;
    }

    public double getNouvelle_valeur() {
        return nouvelle_valeur;
    }

    public void setNouvelle_valeur(double nouvelle_valeur) {
        this.nouvelle_valeur = nouvelle_valeur;
    }

    public long getTarif() {
        return tarif;
    }

    public void setTarif(long tarif) {
        this.tarif = tarif;
    }

    public Consommation getConsommation() {
        return consommation;
    }

    public void setConsommation(Consommation consommation) {
        this.consommation = consommation;
    }

    public Facture() {
    }


}
