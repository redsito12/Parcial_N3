package com.zapateria.zapateria.entidades;

public class Bodega {

    private String codigo;
    private String nombre;
    private String ubicacion;
    private LoteMateriaPrima loteMateriaPrima;

    public Bodega() {
    }

    public Bodega(String codigo, String nombre, String ubicacion, LoteMateriaPrima loteMateriaPrima) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.loteMateriaPrima = loteMateriaPrima;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public LoteMateriaPrima getLoteMateriaPrima() {
        return loteMateriaPrima;
    }

    public void setLoteMateriaPrima(LoteMateriaPrima loteMateriaPrima) {
        this.loteMateriaPrima = loteMateriaPrima;
    }
    
    @Override
    public String toString() {
        return nombre;
    }

}
