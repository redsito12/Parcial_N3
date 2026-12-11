package com.zapateria.zapateria.entidades;

public class AreaEmpresa {

    private String nombre;

    public AreaEmpresa() {
    }

    public AreaEmpresa(String nombre) {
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
