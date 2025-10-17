/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proxecto_cd;

/**
 *
 * @author JESUSMB
 */


public class CD extends Disco {

    // Constructor
    public CD(String nombre, int capacidad, String contenido, String brand) {
        super(nombre, capacidad, contenido, "CD", brand);
    }

    @Override
    public void girarDisco() {
        System.out.println("CD xirando a 200 RPM...");
    }

    @Override
    public void leerDatos() {
        System.out.println("Lendo datos do CD mediante láser...");
    }

    @Override
    public void escribirDatos() {
        System.out.println("Gravando datos no CD co láser... // got you!");
    }

    @Override
    public void almacenarDatos() {
        System.out.println("CD almacenando datos en formato óptico...");
    }
}


