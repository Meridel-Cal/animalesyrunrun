package com.smartzoo;

public class Leon extends Animal {
    private String colorMelena;

    public Leon(String nombre, int edad, String colorMelena) {
        super(nombre, edad); // Hereda de la superclase Animal
        this.colorMelena = colorMelena;
    }

    @Override
    public void desplazarse() {
        System.out.println(nombre + " corre rápidamente en cuatro patas.");
    }
}


