package com.jwtexmple.jwttest.entity;


import javax.persistence.*;
import java.util.Collection;


@Entity
public class Alerte {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id_alerte;
    private String message;
    @OneToMany(mappedBy = "alerte")
    private Collection<Consommation> consommations;

    public Alerte(){}

    public Alerte(Integer id_alerte, String message, Collection<Consommation> consommations) {
        this.id_alerte = id_alerte;
        this.message = message;
        this.consommations = consommations;
    }

    public Integer getId_alerte() {
        return id_alerte;
    }
    

    public void setId_alerte(Integer id_alerte) {
        this.id_alerte = id_alerte;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Collection<Consommation> getConsommations() {
        return consommations;
    }

    public void setConsommations(Collection<Consommation> consommations) {
        this.consommations = consommations;
    }
}