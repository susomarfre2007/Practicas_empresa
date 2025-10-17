/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.proxecto_cd;

/**
 * @author JESUSMB
 */
public class Proxecto_cd {
    
    public static void main(String[] args) {
        
        CD cd = new CD("Música Pop", 1, "Cancións dos 80", "Sony");
        
        cd.girarDisco();
        cd.leerDatos();
        cd.escribirDatos();
        cd.almacenarDatos();
    }
}
