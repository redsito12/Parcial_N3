package com.zapateria.zapateria.entidades;

public class CategoriaCliente {

    private String nombre;

    public CategoriaCliente() {
    }

    public CategoriaCliente( String nombre) {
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
