package com.zapateria.zapateria.entidades;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OrdenProduccion {

    private VarianteZapato varianteZapato;
    private Trabajador trabajador;
    private Pedido pedido;
    private List<EtapaProduccion> etapas;
    
    private Date fechaInicio;
    private Date fechaEstimadaEntrega;
    private int cantidad;
    
    private String estado;

    public OrdenProduccion() {
        this.etapas = new ArrayList<>();
    }

    public OrdenProduccion(Date fechaInicio, Date fechaEstimadaEntrega, int cantidad, String estado, VarianteZapato variante, Trabajador encargado, Pedido pedido) {
        this.fechaInicio = fechaInicio;
        this.fechaEstimadaEntrega = fechaEstimadaEntrega;
        this.cantidad = cantidad;
        this.estado = estado;
        this.varianteZapato = variante;
        this.trabajador = encargado;
        this.pedido = pedido;
        this.etapas = new ArrayList<>();
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaEstimadaEntrega() {
        return fechaEstimadaEntrega;
    }

    public void setFechaEstimadaEntrega(Date fechaEstimadaEntrega) {
        this.fechaEstimadaEntrega = fechaEstimadaEntrega;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public VarianteZapato getVarianteZapato() {
        return varianteZapato;
    }

    public void setVarianteZapato(VarianteZapato varianteZapato) {
        this.varianteZapato = varianteZapato;
    }

    public Trabajador getTrabajador() {
        return trabajador;
    }

    public void setTrabajador(Trabajador trabajador) {
        this.trabajador = trabajador;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public List<EtapaProduccion> getEtapas() {
        return etapas;
    }

    public void setEtapa(List<EtapaProduccion> etapas) {
        this.etapas = etapas;
    }

    public void agregarEtapa(EtapaProduccion item) {
        this.etapas.add(item);
    }

}
