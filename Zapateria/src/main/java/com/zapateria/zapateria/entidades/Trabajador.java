/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.zapateria.zapateria.entidades;

/**
 *
 * @author Yesid
 */
public class Trabajador {

    private String numeroDocumento;
    private String nombre;
    private String apellido;
    private String contacto;
    private TipoDocumento tipoDocumento;
    private Sexo sexo;
    private NivelEducativo nivelEducativo;
    private Cargo cargo;
    private Turno turno;
    private AreaEmpresa area;

    public Trabajador() {
    }

    public Trabajador(String numeroDocumento, String nombre, String apellido, String contacto, TipoDocumento tipoDocumento, Sexo sexo, NivelEducativo nivelEducativo, Cargo cargo, Turno turno, AreaEmpresa area) {
        this.numeroDocumento = numeroDocumento;
        this.nombre = nombre;
        this.apellido = apellido;
        this.contacto = contacto;
        this.tipoDocumento = tipoDocumento;
        this.sexo = sexo;
        this.nivelEducativo = nivelEducativo;
        this.cargo = cargo;
        this.turno = turno;
        this.area = area;
    }

    public String getNumeroDocumento() {
        return numeroDocumento;
    }

    public void setNumeroDocumento(String numeroDocumento) {
        this.numeroDocumento = numeroDocumento;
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

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public TipoDocumento getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(TipoDocumento tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public Sexo getSexo() {
        return sexo;
    }

    public void setSexo(Sexo sexo) {
        this.sexo = sexo;
    }

    public NivelEducativo getNivelEducativo() {
        return nivelEducativo;
    }

    public void setNivelEducativo(NivelEducativo nivelEducativo) {
        this.nivelEducativo = nivelEducativo;
    }

    public Cargo getCargo() {
        return cargo;
    }

    public void setCargo(Cargo cargo) {
        this.cargo = cargo;
    }

    public Turno getTurno() {
        return turno;
    }

    public void setTurno(Turno turno) {
        this.turno = turno;
    }

    public AreaEmpresa getArea() {
        return area;
    }

    public void setArea(AreaEmpresa area) {
        this.area = area;
    }

    @Override
    public String toString() {
        return nombre + " " + apellido;
    }

}
