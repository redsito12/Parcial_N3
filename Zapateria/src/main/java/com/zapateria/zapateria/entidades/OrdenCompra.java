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
public class OrdenCompra {

    private int numeroOrden;
    private Date fecha;
    private String estado;
    private Proveedor proveedor;

    public OrdenCompra() {
    }

    public OrdenCompra(int numeroOrden, Date fecha, String estado, Proveedor proveedor) {
        this.numeroOrden = numeroOrden;
        this.fecha = fecha;
        this.estado = estado;
        this.proveedor = proveedor;
    }

    public int getNumeroOrden() {
        return numeroOrden;
    }

    public void setNumeroOrden(int numeroOrden) {
        this.numeroOrden = numeroOrden;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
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
