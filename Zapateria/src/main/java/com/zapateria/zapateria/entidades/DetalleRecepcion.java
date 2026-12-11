package com.zapateria.zapateria.entidades;

public class DetalleRecepcion {

    private double cantidadRecibida;
    private MateriaPrima materiaPrima;
    private LoteMateriaPrima lote;

    public DetalleRecepcion() {
    }

    public DetalleRecepcion(double cantidadRecibida, MateriaPrima materiaPrima, LoteMateriaPrima lote) {
        this.cantidadRecibida = cantidadRecibida;
        this.materiaPrima = materiaPrima;
        this.lote = lote;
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

    public LoteMateriaPrima getLote() {
        return lote;
    }

    public void setLote(LoteMateriaPrima lote) {
        this.lote = lote;
    }

}
