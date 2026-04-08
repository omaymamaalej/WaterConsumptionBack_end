package com.jwtexmple.jwttest.entity;


import javax.persistence.*;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.util.Date;


@Entity
public class Consommation {
 @Id
 @GeneratedValue(strategy = GenerationType.AUTO)
 private Long code_consommation;
 private  double index_prec;
 private double index_suiv;
 private double quantite_consommation;
 @JsonFormat(pattern="yyyy-MM-dd")
 private Date date_prelevement;

 @OneToOne(cascade = CascadeType.REMOVE)
 @JoinColumn(name = "capteur_id")
 private Capteur capteur;
 @ManyToOne(cascade = CascadeType.ALL)
 @JoinColumn(name="alerte")
 private Alerte alerte;

 public Consommation(Long code_consommation, double quantite_consommation,
                     double index_prec, double index_suiv, Date date_prelevement,
                     Capteur capteur, Alerte alerte) {
  this.code_consommation = code_consommation;
  this.index_prec = index_prec;
  this.index_suiv = index_suiv;
  this.date_prelevement = date_prelevement;
  this.alerte = alerte;
  this.quantite_consommation = quantite_consommation;
  this.capteur = capteur;
 }

 public void setQuantite_consommation(double quantite_consommation) {
  this.quantite_consommation = quantite_consommation;
 }

 public Capteur getCapteur() {
  return capteur;
 }

 public void setCapteur(Capteur capteur) {
  this.capteur = capteur;
 }

 @PrePersist
public void calculateQuantite_Consommation(){
  this.quantite_consommation = index_suiv - index_prec ;
}


 public double getQuantite_consommation() {
  return quantite_consommation;
 }

 public Alerte getAlerte() {
  return alerte;
 }

 public void setAlerte(Alerte alerte) {
  this.alerte = alerte;
 }


 public Consommation() {
 }

 public Long getCode_consommation() {
  return code_consommation;
 }

 public void setCode_consommation(Long code_consommation) {
  this.code_consommation = code_consommation;
 }

 public double getIndex_prec() {
  return index_prec;
 }

 public void setIndex_prec(double index_prec) {
  this.index_prec = index_prec;
 }

 public double getIndex_suiv() {
  return index_suiv;
 }

 public double setIndex_suiv(double index_suiv) {
  return this.index_suiv = index_suiv; }

 public Date getDate_prelevement() {
  return date_prelevement;
 }

 public void setDate_prelevement(Date date_prelevement) {
  this.date_prelevement = date_prelevement;
 }
}
