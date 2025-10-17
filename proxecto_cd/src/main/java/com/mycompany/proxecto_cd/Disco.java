/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proxecto_cd;

/**
 *
 * @author JESUSMB
 */
public class Disco {
   

    protected String nombre;
    protected int capacidad;
    protected String contenido;
    protected String tipo;
    protected String brand; // sin getter ni setter

    // Constructor
    public Disco(String nombre, int capacidad, String contenido, String tipo, String brand) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.contenido = contenido;
        this.tipo = tipo;
        this.brand = brand;
    }

    // Métodos comunes
    public void girarDisco() {
        System.out.println("O disco está xirando...");
    }

    public void leerDatos() {
        System.out.println("Lendo datos do disco...");
    }

    public void escribirDatos() {
        System.out.println("Escribindo datos no disco...");
    }

    public void almacenarDatos() {
        System.out.println("Almacenando datos no disco...");
    }

    // Getters e setters (excepto brand)
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }

    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
}


