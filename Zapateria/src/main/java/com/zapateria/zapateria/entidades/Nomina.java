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
public class Nomina {

    private String periodo;
    private Date fechaLiquidacion;
    private double totalDevengado;
    private double totalDeducciones;
    private double netoPagar;
    private Trabajador trabajador;

    public Nomina() {
    }

    public Nomina(String periodo, Date fechaLiquidacion, double totalDevengado, double totalDeducciones, double netoPagar, Trabajador trabajador) {
        this.periodo = periodo;
        this.fechaLiquidacion = fechaLiquidacion;
        this.totalDevengado = totalDevengado;
        this.totalDeducciones = totalDeducciones;
        this.netoPagar = netoPagar;
        this.trabajador = trabajador;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public Date getFechaLiquidacion() {
        return fechaLiquidacion;
    }

    public void setFechaLiquidacion(Date fechaLiquidacion) {
        this.fechaLiquidacion = fechaLiquidacion;
    }

    public double getTotalDevengado() {
        return totalDevengado;
    }

    public void setTotalDevengado(double totalDevengado) {
        this.totalDevengado = totalDevengado;
    }

    public double getTotalDeducciones() {
        return totalDeducciones;
    }

    public void setTotalDeducciones(double totalDeducciones) {
        this.totalDeducciones = totalDeducciones;
    }

    public double getNetoPagar() {
        return netoPagar;
    }

    public void setNetoPagar(double netoPagar) {
        this.netoPagar = netoPagar;
    }

    public Trabajador getTrabajador() {
        return trabajador;
    }

    public void setTrabajador(Trabajador trabajador) {
        this.trabajador = trabajador;
    }

}
