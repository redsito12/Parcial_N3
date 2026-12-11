package com.zapateria.zapateria.entidades;

public class DireccionEnvio {

    private String direccion;
    private Ciudad ciudad;
    private Departamento departamento;
    private String contacto;

    public DireccionEnvio() {
    }

    public DireccionEnvio(String direccion, String contacto, Ciudad ciudad, Departamento departamento) {
        this.direccion = direccion;
        this.contacto = contacto;
        this.ciudad = ciudad;
        this.departamento = departamento;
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

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }
    
    

}
