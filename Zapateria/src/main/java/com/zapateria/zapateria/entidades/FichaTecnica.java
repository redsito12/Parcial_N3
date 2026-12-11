package com.zapateria.zapateria.entidades;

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
