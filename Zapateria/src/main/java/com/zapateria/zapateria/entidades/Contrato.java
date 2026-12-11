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
public class Contrato {

    private Date fechaInicio;
    private Date fechaFin;
    private double salarioPactado;
    private TipoContrato tipoContrato;
    private Trabajador trabajador;

    public Contrato() {
    }

    public Contrato(Date fechaInicio, Date fechaFin, double salarioPactado, TipoContrato tipoContrato, Trabajador trabajador) {
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.salarioPactado = salarioPactado;
        this.tipoContrato = tipoContrato;
        this.trabajador = trabajador;
    }

    public Date getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(Date fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public Date getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(Date fechaFin) {
        this.fechaFin = fechaFin;
    }

    public double getSalarioPactado() {
        return salarioPactado;
    }

    public void setSalarioPactado(double salarioPactado) {
        this.salarioPactado = salarioPactado;
    }

    public TipoContrato getTipoContrato() {
        return tipoContrato;
    }

    public void setTipoContrato(TipoContrato tipoContrato) {
        this.tipoContrato = tipoContrato;
    }

    public Trabajador getTrabajador() {
        return trabajador;
    }

    public void setTrabajador(Trabajador trabajador) {
        this.trabajador = trabajador;
    }

}
