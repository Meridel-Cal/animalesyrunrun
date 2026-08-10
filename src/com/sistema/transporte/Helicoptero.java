package com.sistema.transporte;

public class Helicoptero extends VehiculoAereo {

    public Helicoptero(String marca, int velocidadMaxima) { super(marca, velocidadMaxima); }

    @Override
    public void moverse() {
        System.out.println("El helicoptero " + marca + " vuela como una mariposa");
    }
}

