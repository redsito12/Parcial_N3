package com.zapateria.zapateria.entidades;

public class Nomina {

    private String periodo;
    private double totalDeducciones;

    public Nomina() {
    }

    public Nomina(String periodo, double totalDeducciones) {
        this.periodo = periodo;
        this.totalDeducciones = totalDeducciones;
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

}
