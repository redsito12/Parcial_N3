package com.zapateria.zapateria.entidades;

public class FichaTecnica {
    
    private VarianteZapato varianteZapato;
    private double cantidadRequerida;
    private MateriaPrima materiaPrima;

    public FichaTecnica() {
    }

    public FichaTecnica(
            VarianteZapato varianteZapato, 
            double cantidadRequerida, 
            MateriaPrima materiaPrima) {
        
        this.varianteZapato = varianteZapato;
        this.cantidadRequerida = cantidadRequerida;
        this.materiaPrima = materiaPrima;
    }

    public VarianteZapato getVarianteZapato() {
        return varianteZapato;
    }

    public void setVarianteZapato(VarianteZapato varianteZapato) {
        this.varianteZapato = varianteZapato;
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
