package com.zapateria.zapateria.entidades;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Pedido {

    private Cliente cliente;
    private DireccionEnvio direccionEnvio;
    private Date fecha;
    private double valorEstimado;
    private EstadoPedido estado;

    public Pedido() {
    }

    public Pedido(Date fecha, double valorEstimado, EstadoPedido estado, Cliente cliente, DireccionEnvio direccionEnvio) {
        this.fecha = fecha;
        this.valorEstimado = valorEstimado;
        this.estado = estado;
        this.cliente = cliente;
        this.direccionEnvio = direccionEnvio;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public double getValorEstimado() {
        return valorEstimado;
    }

    public void setValorEstimado(double valorEstimado) {
        this.valorEstimado = valorEstimado;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public DireccionEnvio getDireccionEnvio() {
        return direccionEnvio;
    }

    public void setDireccionEnvio(DireccionEnvio direccionEnvio) {
        this.direccionEnvio = direccionEnvio;
    }

}
