/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.zapateria.zapateria.entidades;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author Yesid
 */
public class RecepcionCompra {

    private int idRecepcion;
    private Date fechaRecepcion;
    private OrdenCompra ordenCompra;
    private Bodega bodega;
    private List<DetalleRecepcion> detalles;

    public RecepcionCompra() {
        this.detalles = new ArrayList<>();
    }

    public RecepcionCompra(int idRecepcion, Date fechaRecepcion, OrdenCompra ordenCompra, Bodega bodega) {
        this.idRecepcion = idRecepcion;
        this.fechaRecepcion = fechaRecepcion;
        this.ordenCompra = ordenCompra;
        this.bodega = bodega;
        this.detalles = new ArrayList<>();
    }

    public int getIdRecepcion() {
        return idRecepcion;
    }

    public void setIdRecepcion(int idRecepcion) {
        this.idRecepcion = idRecepcion;
    }

    public Date getFechaRecepcion() {
        return fechaRecepcion;
    }

    public void setFechaRecepcion(Date fechaRecepcion) {
        this.fechaRecepcion = fechaRecepcion;
    }

    public OrdenCompra getOrdenCompra() {
        return ordenCompra;
    }

    public void setOrdenCompra(OrdenCompra ordenCompra) {
        this.ordenCompra = ordenCompra;
    }

    public Bodega getBodega() {
        return bodega;
    }

    public void setBodega(Bodega bodega) {
        this.bodega = bodega;
    }

    public List<DetalleRecepcion> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleRecepcion> detalles) {
        this.detalles = detalles;
    }

    public void agregarDetalle(DetalleRecepcion item) {
        this.detalles.add(item);
    }

}
