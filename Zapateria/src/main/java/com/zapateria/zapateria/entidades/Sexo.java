package com.zapateria.zapateria.entidades;

public class Sexo {

    private String nombre;

    public Sexo() {
    }

    public Sexo(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }

}
