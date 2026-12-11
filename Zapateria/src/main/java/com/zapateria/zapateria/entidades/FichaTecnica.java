/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.zapateria.zapateria.entidades;

/**
 *
 * @author Yesid
 */
public class FichaTecnica {

    private double cantidadRequerida;
    private MateriaPrima materiaPrima;

    public FichaTecnica() {
    }

    public FichaTecnica(double cantidadRequerida, MateriaPrima materiaPrima) {
        this.cantidadRequerida = cantidadRequerida;
        this.materiaPrima = materiaPrima;
    }

    public double getCantidadRequerida() {
        return cantidadRequerida;
    }

    public void setCantidadRequerida(double cantidadRequerida) {
        this.cantidadRequerida = cantidadRequerida;
    }

    public MateriaPrima getMateriaPrima() {
        return materiaPrima;
    }

    public void setMateriaPrima(MateriaPrima materiaPrima) {
        this.materiaPrima = materiaPrima;
    }

}
