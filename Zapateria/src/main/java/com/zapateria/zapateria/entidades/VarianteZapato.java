package com.zapateria.zapateria.entidades;

import java.util.ArrayList;
import java.util.List;

public class VarianteZapato {

    private String talla;
    private String color;
    private double precioUnitario;
    private int stock;
    private ModeloZapato modeloZapato;
    private List<FichaTecnica> fichaTecnica;

    public VarianteZapato() {
        this.fichaTecnica = new ArrayList<>();
    }

    public VarianteZapato(String talla, String color, double precioUnitario, int stock, FichaTecnica fichaTecnica, ModeloZapato modeloZapato) {
        this.talla = talla;
        this.color = color;
        this.precioUnitario = precioUnitario;
        this.stock = stock;
        this.fichaTecnica = new ArrayList<>();
        this.modeloZapato = modeloZapato;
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

    public ModeloZapato getModeloZapato() {
        return modeloZapato;
    }

    public void setModeloZapato(ModeloZapato modeloZapato) {
        this.modeloZapato = modeloZapato;
    }

    public List<FichaTecnica> getFichaTecnica() {
        return fichaTecnica;
    }

    public void setFichaTecnica(List<FichaTecnica> fichaTecnica) {
        this.fichaTecnica = fichaTecnica;
    }
    
    public void agregarFichaTecnica(FichaTecnica item) {
        this.fichaTecnica.add(item);
    }
}
