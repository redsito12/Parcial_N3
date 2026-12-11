package com.zapateria.zapateria.entidades;

import java.util.Date;

public class LoteMateriaPrima {

    private String codigoLote;
    private MateriaPrima materiaPrima;
    private Date fechaIngreso;
    private double cantidad;

    public LoteMateriaPrima() {
    }

    public LoteMateriaPrima(String codigoLote, Date fechaIngreso, double cantidad, MateriaPrima materiaPrima) {
        this.codigoLote = codigoLote;
        this.fechaIngreso = fechaIngreso;
        this.cantidad = cantidad;
        this.materiaPrima = materiaPrima;
    }

    public String getCodigoLote() {
        return codigoLote;
    }

    public void setCodigoLote(String codigoLote) {
        this.codigoLote = codigoLote;
    }

    public Date getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(Date fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    public MateriaPrima getMateriaPrima() {
        return materiaPrima;
    }

    public void setMateriaPrima(MateriaPrima materiaPrima) {
        this.materiaPrima = materiaPrima;
    }

    @Override
    public String toString() {
        return codigoLote;
    }

}
