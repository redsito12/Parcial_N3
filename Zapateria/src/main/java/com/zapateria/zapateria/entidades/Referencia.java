package com.zapateria.zapateria.entidades;

public class Referencia {
    private String referencia;

    public String getReferencia() {
        return referencia;
    }

    public void setReferencia(String referencia) {
        this.referencia = referencia;
    }

    @Override
    public String toString() {
        return "Referencia{" + "referencia=" + referencia + '}';
    }
}
