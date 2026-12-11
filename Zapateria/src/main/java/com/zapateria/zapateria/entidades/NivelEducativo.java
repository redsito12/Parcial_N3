package com.zapateria.zapateria.entidades;

public class NivelEducativo {

    private String nombre;

    public NivelEducativo() {
    }

    public NivelEducativo(int idNivel, String nombre) {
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
