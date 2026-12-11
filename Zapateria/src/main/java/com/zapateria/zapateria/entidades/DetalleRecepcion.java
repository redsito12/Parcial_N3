package com.zapateria.zapateria.entidades;

public class DetalleRecepcion {

    private double cantidadRecibida;
    private MateriaPrima materiaPrima;
    private LoteMateriaPrima lote;
    private RecepcionCompra recepcion;

    public DetalleRecepcion() {
    }

    public DetalleRecepcion(double cantidadRecibida, MateriaPrima materiaPrima, LoteMateriaPrima lote, RecepcionCompra recepcion) {
        this.cantidadRecibida = cantidadRecibida;
        this.materiaPrima = materiaPrima;
        this.lote = lote;
        this.recepcion = recepcion;
    }

    public double getCantidadRecibida() {
        return cantidadRecibida;
    }

    public void setCantidadRecibida(double cantidadRecibida) {
        this.cantidadRecibida = cantidadRecibida;
    }

    public MateriaPrima getMateriaPrima() {
        return materiaPrima;
    }

    public void setMateriaPrima(MateriaPrima materiaPrima) {
        this.materiaPrima = materiaPrima;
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
