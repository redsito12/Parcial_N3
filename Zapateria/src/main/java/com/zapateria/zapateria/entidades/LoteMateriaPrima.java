/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.zapateria.zapateria.entidades;

import java.util.Date;

/**
 *
 * @author Yesid
 */
public class LoteMateriaPrima {

    private String codigoLote;
    private Date fechaIngreso;
    private double cantidad;
    private MateriaPrima materiaPrima;
    private Bodega bodega;

    public LoteMateriaPrima() {
    }

    public LoteMateriaPrima(String codigoLote, Date fechaIngreso, double cantidad, MateriaPrima materiaPrima, Bodega bodega) {
        this.codigoLote = codigoLote;
        this.fechaIngreso = fechaIngreso;
        this.cantidad = cantidad;
        this.materiaPrima = materiaPrima;
        this.bodega = bodega;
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

    public Bodega getBodega() {
        return bodega;
    }

    public void setBodega(Bodega bodega) {
        this.bodega = bodega;
    }

    @Override
    public String toString() {
        return codigoLote;
    }

}
