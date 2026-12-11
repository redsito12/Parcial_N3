package com.zapateria.zapateria.entidades;

public class DetalleOrdenCompra {
    
    private OrdenCompra ordenCompra;
    private MateriaPrima materiaPrima;
    private double cantidad;
    private double precioUnitario;
    
    public DetalleOrdenCompra() {}

    public DetalleOrdenCompra(OrdenCompra ordenCompra, MateriaPrima materiaPrima, double cantidad, double precioUnitario) {
        this.ordenCompra = ordenCompra;
        this.materiaPrima = materiaPrima;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public OrdenCompra getOrdenCompra() {
        return ordenCompra;
    }

    public void setOrdenCompra(OrdenCompra ordenCompra) {
        this.ordenCompra = ordenCompra;
    }

    public MateriaPrima getMateriaPrima() {
        return materiaPrima;
    }

    public void setMateriaPrima(MateriaPrima materiaPrima) {
        this.materiaPrima = materiaPrima;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }
}
