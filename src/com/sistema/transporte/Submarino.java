package com.sistema.transporte;

public class Submarino extends VehiculoMarino {

    public Submarino(String marca, int velocidadMaxima) { super(marca, velocidadMaxima); }

    @Override
    public void moverse() {
        System.out.println("El submarino " + marca + " hace glu glu glu en el mar.");
    }
}

