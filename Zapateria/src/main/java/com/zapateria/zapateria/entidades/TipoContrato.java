package com.zapateria.zapateria.entidades;

public class TipoContrato {

    private String nombre;

    public TipoContrato() {
    }

    public TipoContrato(String nombre) {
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
