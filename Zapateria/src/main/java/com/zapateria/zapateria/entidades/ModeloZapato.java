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
public class ModeloZapato {

    private String referencia;
    private String nombre;
    private List<VarianteZapato> variantes;

    public ModeloZapato() {
        this.variantes = new ArrayList<>();
    }

    public ModeloZapato(String referencia, String nombre) {
        this.referencia = referencia;
        this.nombre = nombre;
        this.variantes = new ArrayList<>();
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

    public List<VarianteZapato> getVariantes() {
        return variantes;
    }

    public void setVariantes(List<VarianteZapato> variantes) {
        this.variantes = variantes;
    }

    public void agregarVariante(VarianteZapato item) {
        this.variantes.add(item);
    }

    @Override
    public String toString() {
        return referencia + " - " + nombre;
    }

}
