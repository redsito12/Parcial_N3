/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.zapateria.zapateria.entidades;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Yesid
 */
public class VarianteZapato {

    private String talla;
    private String color;
    private double precioUnitario;
    private int stock;
    private List<FichaTecnica> fichasTecnicas;

    public VarianteZapato() {
        this.fichasTecnicas = new ArrayList<>();
    }

    public VarianteZapato(String talla, String color, double precioUnitario, int stock) {
        this.talla = talla;
        this.color = color;
        this.precioUnitario = precioUnitario;
        this.stock = stock;
        this.fichasTecnicas = new ArrayList<>();
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public List<FichaTecnica> getFichasTecnicas() {
        return fichasTecnicas;
    }

    public void setFichasTecnicas(List<FichaTecnica> fichasTecnicas) {
        this.fichasTecnicas = fichasTecnicas;
    }

    public void agregarFichaTecnica(FichaTecnica item) {
        this.fichasTecnicas.add(item);
    }

}
