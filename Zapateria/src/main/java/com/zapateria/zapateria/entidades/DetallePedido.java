/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.zapateria.zapateria.entidades;

/**
 *
 * @author Yesid
 */
public class DetallePedido {

    private int cantidad;
    private double precioUnitario;
    private VarianteZapato variante;

    public DetallePedido() {
    }

    public DetallePedido(int cantidad, double precioUnitario, VarianteZapato variante) {
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.variante = variante;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public VarianteZapato getVariante() {
        return variante;
    }

    public void setVariante(VarianteZapato variante) {
        this.variante = variante;
    }

}
