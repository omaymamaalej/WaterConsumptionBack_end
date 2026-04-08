package com.jwtexmple.jwttest.entity;



import com.fasterxml.jackson.annotation.JsonIgnore;

import javax.persistence.*;

import java.util.Date;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Entity
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String userName;
    private String userFirstName;
    private String userLastName;
    private String userPassword;
    private String userNumero;
    @Temporal(TemporalType.DATE)
    private Date date_creation;
    private boolean enabled;
    private String activationkey;
  /*  @Column(length = 300000)
    private String photo;*/
    @Transient
    private String pass;
private  String email;
    @ManyToMany(fetch= FetchType.EAGER)
    @JoinTable(name = "USER_ROLE",
            joinColumns = {
                    @JoinColumn(name = "USER_ID")
            },
            inverseJoinColumns = {
                    @JoinColumn(name = "ROLE_ID")
            })

    private Set<Role>roles;



    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public String getActivationkey() {
        return activationkey;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    public void setActivationkey(String activationkey) {
        this.activationkey = activationkey;
    }

    public String getUserNumero() {
        return userNumero;
    }

    public void setUserNumero(String userNumero) {
        this.userNumero = userNumero;
    }
    

	public User(Long id, String userName, String userFirstName,
                String userLastName, String userPassword, String email,
                Set<Role> roles,String userNumero, String activationkey,
                boolean enabled,String pass) {
        this.id = id;
        this.userName = userName;
        this.userFirstName = userFirstName;
        this.userLastName = userLastName;
        this.userPassword = userPassword;
        this.email = email;
        this.roles = roles;
        this.userNumero = userNumero;
        this.activationkey = activationkey;
        this.enabled = enabled;
        this.pass = pass;
        
    }

    public User() {
    	
    }
    


	public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }


    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserFirstName() {
        return userFirstName;
    }

    public void setUserFirstName(String userFirstName) {
        this.userFirstName = userFirstName;
    }

    public String getUserLastName() {
        return userLastName;
    }

    public void setUserLastName(String userLastName) {
        this.userLastName = userLastName;
    }

    public String getUserPassword() {
        return userPassword;
    }

    public void setUserPassword(String userPassword) {
        this.userPassword = userPassword;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }
}
