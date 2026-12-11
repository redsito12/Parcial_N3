package com.zapateria.zapateria.entidades;

public class EtapaProduccion {

    private String nombre;

    public EtapaProduccion() {
    }

    public EtapaProduccion(String nombre) {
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
