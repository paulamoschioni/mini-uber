package com.paulamoschioni.miniuber;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity             
public class Motorista {
    @Id
    private Long id;
    private String placaCarro;


public Motorista(){
    id = null;
    placaCarro = null;
}

public Long getId(){
    return id;
}

public String getPlacaCarro(){
    return placaCarro;
}

public void setPlacaCarro(String p){
    placaCarro = p;
}

public void setId(Long i){
    id = i;
}
}