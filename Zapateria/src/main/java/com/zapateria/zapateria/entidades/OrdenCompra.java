package com.zapateria.zapateria.entidades;

public class OrdenCompra {

    private String estado;
    private Proveedor proveedor;

    public OrdenCompra() {
    }

    public OrdenCompra(String estado, Proveedor proveedor) {
        this.estado = estado;
        this.proveedor = proveedor;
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
