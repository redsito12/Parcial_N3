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
public class Cliente {

    private String nombre;
    private String apellido;
    private String numeroDocumento;
    private String direccion;
    private String telefono;
    private String correo;
    private TipoDocumento tipoDocumento;
    private CategoriaCliente categoria;
    private List<DireccionEnvio> direccionesEnvio;

    public Cliente() {
        this.direccionesEnvio = new ArrayList<>();
    }

    public Cliente(String nombre, String apellido, String numeroDocumento, String direccion, String telefono, String correo, TipoDocumento tipoDocumento, CategoriaCliente categoria) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.numeroDocumento = numeroDocumento;
        this.direccion = direccion;
        this.telefono = telefono;
        this.correo = correo;
        this.tipoDocumento = tipoDocumento;
        this.categoria = categoria;
        this.direccionesEnvio = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public TipoDocumento getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(TipoDocumento tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public CategoriaCliente getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaCliente categoria) {
        this.categoria = categoria;
    }

    public List<DireccionEnvio> getDireccionesEnvio() {
        return direccionesEnvio;
    }

    public void setDireccionesEnvio(List<DireccionEnvio> direccionesEnvio) {
        this.direccionesEnvio = direccionesEnvio;
    }

    public void agregarDireccionEnvio(DireccionEnvio item) {
        this.direccionesEnvio.add(item);
    }

    @Override
    public String toString() {
        return nombre + " " + apellido;
    }

}
