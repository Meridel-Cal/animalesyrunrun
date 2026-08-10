package com.sistema.transporte;

public class Avion extends VehiculoAereo {

    public Avion(String marca, int velocidadMaxima) { super(marca, velocidadMaxima); }

    @Override
    public void moverse() {
        System.out.println("El avion " + marca + " vuela por el aire.");
    }
}

