package com.zapateria.zapateria.entidades;

import java.util.ArrayList;
import java.util.List;

public class ModeloZapato {

    private String referencia;
    private String nombre;
    private List<VarianteZapato> varianteZapato;

    public ModeloZapato() {
        this.varianteZapato = new ArrayList<>();
    }

    public ModeloZapato(String referencia, String nombre) {
        this.referencia = referencia;
        this.nombre = nombre;
        this.varianteZapato = new ArrayList<>();
    }

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<VarianteZapato> getVarianteZapato() {
        return varianteZapato;
    }

    public void setVarianteZapato(List<VarianteZapato> varianteZapato) {
        this.varianteZapato = varianteZapato;
    }

    @Override
    public String toString() {
        return referencia + " - " + nombre;
    }

}
