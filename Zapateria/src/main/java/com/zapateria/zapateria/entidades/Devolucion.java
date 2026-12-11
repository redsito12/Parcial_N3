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
public class Devolucion {

    private Date fecha;
    private String motivo;
    private int cantidadDevuelta;
    private String estado;
    private DetallePedido detallePedido;
    private Factura factura;
    private NotaCredito notaCredito;

    public Devolucion() {
    }

    public Devolucion(Date fecha, String motivo, int cantidadDevuelta, String estado, DetallePedido detallePedido, Factura factura, NotaCredito notaCredito) {
        this.fecha = fecha;
        this.motivo = motivo;
        this.cantidadDevuelta = cantidadDevuelta;
        this.estado = estado;
        this.detallePedido = detallePedido;
        this.factura = factura;
        this.notaCredito = notaCredito;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public int getCantidadDevuelta() {
        return cantidadDevuelta;
    }

    public void setCantidadDevuelta(int cantidadDevuelta) {
        this.cantidadDevuelta = cantidadDevuelta;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public DetallePedido getDetallePedido() {
        return detallePedido;
    }

    public void setDetallePedido(DetallePedido detallePedido) {
        this.detallePedido = detallePedido;
    }

    public Factura getFactura() {
        return factura;
    }

    public void setFactura(Factura factura) {
        this.factura = factura;
    }

    public NotaCredito getNotaCredito() {
        return notaCredito;
    }

    public void setNotaCredito(NotaCredito notaCredito) {
        this.notaCredito = notaCredito;
    }

}
