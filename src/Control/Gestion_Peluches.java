/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Control;

import Modelo.Peluches;
import java.util.ArrayList;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Alonso
 */
public class Gestion_Peluches {
    private static Gestion_Peluches uniqueInstance;
    private ArrayList<Peluches> lista_peluches = new ArrayList<>();

    public Gestion_Peluches() {
    }
    
    //Patrón Singleton:
    public static Gestion_Peluches getInstancia(){
        if(uniqueInstance==null){
            uniqueInstance = new Gestion_Peluches();
        }
        return uniqueInstance;
    }
    
    public double obtener_Precio(String peluche){
        switch (peluche) {
            case "Freddy":
                return 25.00;
            case "Bonnie":
                return 15.10;
            case "Chica":
                return 20.15;
            case "Foxy":
                return 20.15;
            case "Puppet":
                return 30.00;
            case "Glamrock Freddy":
                return 25.50;
            case "Vanny":
                return 20.55;
            default:
                return 0;
        }
    }
    
    public void agregar_Peluche(Peluches peluches){
        lista_peluches.add(peluches);
    }
    
    public void mostrar_Peluches(JTable tablita){
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("Peluche");
        modelo.addColumn("Precio");
        for (Peluches peluches : lista_peluches) {
            Object[]fila = {peluches.getPeluche(), peluches.getPrecio()};
            modelo.addRow(fila);
        }
        tablita.setModel(modelo);
    }
    
    public double dinero_Total(){
        double suma = 0;
        for (Peluches peluches : lista_peluches) {
            suma+=peluches.getPrecio();
        }
        return suma;
    }
}
