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
public class OrdenProduccion {

    private Date fechaInicio;
    private Date fechaEstimadaEntrega;
    private int cantidad;
    private String estado;
    private VarianteZapato variante;
    private Trabajador encargado;
    private Pedido pedido;
    private List<EtapaProduccion> etapas;

    public OrdenProduccion() {
        this.etapas = new ArrayList<>();
    }

    public OrdenProduccion(Date fechaInicio, Date fechaEstimadaEntrega, int cantidad, String estado, VarianteZapato variante, Trabajador encargado, Pedido pedido) {
        this.fechaInicio = fechaInicio;
        this.fechaEstimadaEntrega = fechaEstimadaEntrega;
        this.cantidad = cantidad;
        this.estado = estado;
        this.variante = variante;
        this.encargado = encargado;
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

    public VarianteZapato getVariante() {
        return variante;
    }

    public void setVariante(VarianteZapato variante) {
        this.variante = variante;
    }

    public Trabajador getEncargado() {
        return encargado;
    }

    public void setEncargado(Trabajador encargado) {
        this.encargado = encargado;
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

    public void setEtapas(List<EtapaProduccion> etapas) {
        this.etapas = etapas;
    }

    public void agregarEtapa(EtapaProduccion item) {
        this.etapas.add(item);
    }

}
