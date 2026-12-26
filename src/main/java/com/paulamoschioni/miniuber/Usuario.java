package com.paulamoschioni.miniuber;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity             
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String senhaHash;
    private String bio;

    public Usuario(){
        id = null;
        nome = email = senhaHash = bio = null;
    }

    public Long getId(){
        return id;
    }
    public String getNome(){
        return nome;
    }
    public String getEmail(){
        return email;
    }
    public String getSenhaHash(){
        return senhaHash;
    }
    public String getBio(){
        return bio;
    }


    public void setNome(String n){
        nome = n;
    }
    public void setEmail(String e){
        email = e;
    }
    public void setSenhaHash(String s){
        senhaHash = s;
    }
    public void setBio(String b){
        bio = b;
    }
}


