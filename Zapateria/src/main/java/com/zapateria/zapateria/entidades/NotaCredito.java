package com.zapateria.zapateria.entidades;

import java.util.Date;

public class NotaCredito {

    private String numero;
    private Factura factura;
    private Date fecha;
    private double valor;

    private Devolucion devolucion;
    
    public NotaCredito() {
    }

    public NotaCredito(String numero, Date fecha, double valor, Factura factura, Devolucion devolucion) {
        this.numero = numero;
        this.fecha = fecha;
        this.valor = valor;
        this.factura = factura;
        this.devolucion = devolucion;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public Factura getFactura() {
        return factura;
    }

    public void setFactura(Factura factura) {
        this.factura = factura;
    }

    public Devolucion getDevolucion() {
        return devolucion;
    }

    public void setDevolucion(Devolucion devolucion) {
        this.devolucion = devolucion;
    }
   
    @Override
    public String toString() {
        return numero;
    }

}
