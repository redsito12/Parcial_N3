package com.zapateria.zapateria.entidades;

public class DetallePedido {

    private double precioUnitario;
    private VarianteZapato variante;
    private int cantidad;
    private Pedido pedido;
    
    public DetallePedido() {
    }

    public DetallePedido(
            double precioUnitario, 
            VarianteZapato variante, 
            int cantidad, 
            Pedido pedido) {
        
        this.precioUnitario = precioUnitario;
        this.variante = variante;
        this.cantidad = cantidad;
        this.pedido = pedido;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public VarianteZapato getVariante() {
        return variante;
    }

    public void setVariante(VarianteZapato variante) {
        this.variante = variante;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }
    
    
}
