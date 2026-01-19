/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Alonso
 */
public class Peluches {
    String nombre_peluche;
    double precio;

    public Peluches(String nombre_peluche) {
        this.nombre_peluche = nombre_peluche;
    }

    public String getPeluche() {
        return nombre_peluche;
    }

    public void setPeluche(String nombre_peluche) {
        this.nombre_peluche = nombre_peluche;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
}
