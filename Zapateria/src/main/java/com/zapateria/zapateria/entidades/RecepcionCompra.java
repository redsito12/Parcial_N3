package com.zapateria.zapateria.entidades;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class RecepcionCompra {

    private OrdenCompra ordenCompra;
    private Bodega bodega;
    private Date fechaRecepcion;

    public RecepcionCompra() {
    }

    public RecepcionCompra(Date fechaRecepcion, OrdenCompra ordenCompra, Bodega bodega) {
        this.fechaRecepcion = fechaRecepcion;
        this.ordenCompra = ordenCompra;
        this.bodega = bodega;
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
}
