package com.zapateria.zapateria.entidades;

import java.util.ArrayList;
import java.util.List;

public class ModeloZapato {

    private Referencia referencia;
    private String nombre;
    private List<VarianteZapato> variantes;

    public ModeloZapato() {
        this.variantes = new ArrayList<>();
    }

    public ModeloZapato(Referencia referencia, String nombre) {
        this.referencia = referencia;
        this.nombre = nombre;
        this.variantes = new ArrayList<>();
    }

    @Override
    public String toString() {
        return referencia + " - " + nombre;
    }

}
