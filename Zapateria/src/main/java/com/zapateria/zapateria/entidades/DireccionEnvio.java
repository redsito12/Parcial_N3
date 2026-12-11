/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.zapateria.zapateria.entidades;

/**
 *
 * @author Yesid
 */
public class DireccionEnvio {

    private String direccion;
    private String contacto;
    private Ciudad ciudad;

    public DireccionEnvio() {
    }

    public DireccionEnvio(String direccion, String contacto, Ciudad ciudad) {
        this.direccion = direccion;
        this.contacto = contacto;
        this.ciudad = ciudad;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public Ciudad getCiudad() {
        return ciudad;
    }

    public void setCiudad(Ciudad ciudad) {
        this.ciudad = ciudad;
    }

}
