// Archivo: Animal.java (Superclase abstracta)
package com.smartzoo;

public abstract class Animal {
    protected String nombre;
    protected int edad;

    public Animal(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Método abstracto que obliga a las subclases a implementarlo
    public abstract void desplazarse();
}
