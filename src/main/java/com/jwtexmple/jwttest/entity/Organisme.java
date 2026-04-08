package com.jwtexmple.jwttest.entity;



import javax.persistence.*;


@Entity
public class Organisme  {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String secteur_activite;
    private String nom_organisme;
    private int siren;
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Organisme(Long id, String secteur_activite, String nom_organisme, int siren, User user) {
        this.id = id;
        this.secteur_activite = secteur_activite;
        this.nom_organisme = nom_organisme;
        this.siren = siren;
        this.user = user;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Organisme() {
    }

    public String getSecteur_activite() {
        return secteur_activite;
    }

    public void setSecteur_activite(String secteur_activite) {
        this.secteur_activite = secteur_activite;
    }

    public String getNom_organisme() {
        return nom_organisme;
    }

    public void setNom_organisme(String nom_organisme) {
        this.nom_organisme = nom_organisme;
    }

    public int getSiren() {
        return siren;
    }

    public void setSiren(int siren) {
        this.siren = siren;
    }
}
