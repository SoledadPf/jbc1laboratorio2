package edu.cibertec.entity;

import org.springframework.stereotype.Component;

@Component
public class HolaMundoEntity {

    private String nombre;

    public HolaMundoEntity() {
    }

    public HolaMundoEntity(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

}
