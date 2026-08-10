package com.sistema.transporte;

public class Barco extends VehiculoMarino {

    public Barco(String marca, int velocidadMaxima) { super(marca, velocidadMaxima); }

    @Override
    public void moverse() {
        System.out.println("El barco " + marca + " nada como pez.");
    }
}

