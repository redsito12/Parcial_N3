/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.zapateria.zapateria.entidades;

/**
 *
 * Valores: Técnico, Tecnólogo, Profesional
 *
 * @author Yesid
 */
public class NivelEducativo {

    private int idNivel;
    private String nombre;

    public NivelEducativo() {
    }

    public NivelEducativo(int idNivel, String nombre) {
        this.idNivel = idNivel;
        this.nombre = nombre;
    }

    public int getIdNivel() {
        return idNivel;
    }

    public void setIdNivel(int idNivel) {
        this.idNivel = idNivel;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }

}
