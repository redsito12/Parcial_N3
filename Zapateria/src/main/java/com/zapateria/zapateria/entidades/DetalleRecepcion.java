package com.zapateria.zapateria.entidades;

public class DetalleRecepcion {

    private double cantidadRecibida;
    private LoteMateriaPrima lote;
    private RecepcionCompra recepcion;

    public DetalleRecepcion() {
    }

    public DetalleRecepcion(double cantidadRecibida, LoteMateriaPrima lote, RecepcionCompra recepcion) {
        this.cantidadRecibida = cantidadRecibida;
        this.lote = lote;
        this.recepcion = recepcion;
    }

    public double getCantidadRecibida() {
        return cantidadRecibida;
    }

    public void setCantidadRecibida(double cantidadRecibida) {
        this.cantidadRecibida = cantidadRecibida;
    }

    public RecepcionCompra getRecepcion() {
        return recepcion;
    }

    public void setRecepcion(RecepcionCompra recepcion) {
        this.recepcion = recepcion;
    }

    public LoteMateriaPrima getLote() {
        return lote;
    }

    public void setLote(LoteMateriaPrima lote) {
        this.lote = lote;
    }

}
