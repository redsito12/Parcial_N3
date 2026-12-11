package com.zapateria.zapateria.entidades;

public class Turno {

    private String jornada;

    public Turno() {
    }

    public Turno(String jornada) {
        this.jornada = jornada;
    }

    public String getJornada() {
        return jornada;
    }

    public void setJornada(String jornada) {
        this.jornada = jornada;
    }

    @Override
    public String toString() {
        return jornada;
    }

}
