package com.zapateria.zapateria.entidades;

public class MateriaPrima {

    private String nombre;
    private String unidadMedida;
    private double stock;

    public MateriaPrima() {
    }

    public MateriaPrima(String nombre, String unidadMedida, double stock) {
        this.nombre = nombre;
        this.unidadMedida = unidadMedida;
        this.stock = stock;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }

    public double getStock() {
        return stock;
    }

    public void setStock(double stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return nombre;
    }

}
