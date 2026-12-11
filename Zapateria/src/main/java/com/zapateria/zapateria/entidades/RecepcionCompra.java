package com.zapateria.zapateria.entidades;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class RecepcionCompra {

    private Date fechaRecepcion;
    private OrdenCompra ordenCompra;
    private Bodega bodega;
    private List<DetalleRecepcion> detalles;

    public RecepcionCompra() {
        this.detalles = new ArrayList<>();
    }

    public RecepcionCompra(Date fechaRecepcion, OrdenCompra ordenCompra, Bodega bodega) {
        this.fechaRecepcion = fechaRecepcion;
        this.ordenCompra = ordenCompra;
        this.bodega = bodega;
        this.detalles = new ArrayList<>();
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
