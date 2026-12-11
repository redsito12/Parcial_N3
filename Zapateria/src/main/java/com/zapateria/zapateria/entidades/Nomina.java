package com.zapateria.zapateria.entidades;

public class Nomina {

    private Trabajador trabajador;
    private String periodo;
    private double totalDeducciones;

    public Nomina() {
    }

    public Nomina(String periodo, double totalDeducciones, Trabajador trabajador) {
        this.periodo = periodo;
        this.totalDeducciones = totalDeducciones;
        this.trabajador = trabajador;
    }

    public String getPeriodo() {
        return periodo;
    }

    public void setPeriodo(String periodo) {
        this.periodo = periodo;
    }

    public double getTotalDeducciones() {
        return totalDeducciones;
    }

    public void setTotalDeducciones(double totalDeducciones) {
        this.totalDeducciones = totalDeducciones;
    }

    public Trabajador getTrabajador() {
        return trabajador;
    }

    public void setTrabajador(Trabajador trabajador) {
        this.trabajador = trabajador;
    }
}
