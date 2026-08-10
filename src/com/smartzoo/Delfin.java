// Archivo: Delfin.java
package com.smartzoo;

public class Delfin extends Animal {
    private double metrosProfundidad;

    public Delfin(String nombre, int edad, double metrosProfundidad) {
        super(nombre, edad);
        this.metrosProfundidad = metrosProfundidad;
    }

    @Override
    public void desplazarse() {
        System.out.println(nombre + " nada velozmente a " + metrosProfundidad + " metros de profundidad.");
    }
}

