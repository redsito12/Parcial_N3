package com.zapateria.zapateria.entidades;

public class OrdenCompra {

    private int numeroOrden;
    private String estado;
    private Proveedor proveedor;

    public OrdenCompra() {
    }

    public OrdenCompra(int numeroOrden, String estado, Proveedor proveedor) {
        this.numeroOrden = numeroOrden;
        this.estado = estado;
        this.proveedor = proveedor;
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

}
