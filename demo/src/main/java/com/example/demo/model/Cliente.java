// package demo.src.main.java.com.example.demo.model;
package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private Long id;
    private String nombre;
    private String email;

    public Cliente () {
    }

    public Cliente (String nombre, String email){

        this.nombre = nombre;
        this.email = email;
    }

    public void setId (Long id) {

        this.id = id;
    }

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public String getEmail(){
        return email;
    }

    public void setEmail(Strin email) {
        this.email = email;
    }
}

@Override public String toString () {
    return "cliente{" +
            "id" + id +
            ",nombre" + nombre +
            ",email" + email +
            "}";
}
