package com.zapateria.zapateria.entidades;

public class MetodoPago {

    private String nombre;

    public MetodoPago() {
    }

    public MetodoPago(String nombre) {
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
