package com.zapateria.zapateria.entidades;

import java.util.List;
import java.util.ArrayList;

public class OrdenCompra {

    private int numeroOrden;
    private String estado;
    private Proveedor proveedor;
    private List<DetalleOrdenCompra> detalles;

    public OrdenCompra() {
    }

    public OrdenCompra(int numeroOrden, String estado, Proveedor proveedor, DetalleOrdenCompra detalles) {
        this.numeroOrden = numeroOrden;
        this.estado = estado;
        this.proveedor = proveedor;
        this.detalles = new ArrayList<>();
    }

    public int getNumeroOrden() {
        return numeroOrden;
    }

    public void setNumeroOrden(int numeroOrden) {
        this.numeroOrden = numeroOrden;
    }
    
    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public List<DetalleOrdenCompra> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetalleOrdenCompra> detalles) {
        this.detalles = detalles;
    }
    
    public void agregarDetalle(DetalleOrdenCompra detalle) {
        if (detalles == null) {
            detalles = new ArrayList<>();
        }

        detalle.setOrdenCompra(this);
        detalles.add(detalle);
    }
}
