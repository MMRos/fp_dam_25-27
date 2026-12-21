/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package herencia;

/**
 *
 * @author marcm
 */
    
public class Hijo extends Progenitor {

    public Hijo(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void mesada() {
        System.out.println("El hijo recibe la mesada.");
    }
    
}
