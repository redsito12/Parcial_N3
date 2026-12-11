package com.zapateria.zapateria.entidades;

public class DetallePedido {

    private double precioUnitario;
    private VarianteZapato variante;

    public DetallePedido() {
    }

    public DetallePedido(double precioUnitario, VarianteZapato variante) {
        this.precioUnitario = precioUnitario;
        this.variante = variante;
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
