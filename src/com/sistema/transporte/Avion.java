package com.sistema.transporte;

public class Avion extends VehiculoAereo {

    private int capacidadPasajeros;
    private double altitudCrucero; // en metros o pies

    public Avion(String marca, int velocidadMaxima, int capacidadPasajeros, double altitudCrucero) {
        super(marca, velocidadMaxima); // Inicializa lo que pertenece al padre (Vehiculo)
        this.capacidadPasajeros = capacidadPasajeros;
        this.altitudCrucero = altitudCrucero;
    }

    @Override
    public void moverse() {
        System.out.println("El avion " + marca + " vuela por el aire.");
    }

    public int getCapacidadPasajeros(){
        return this.capacidadPasajeros;
    }

    public void setCapacidadPasajerose(int capacidadPasajeros){
        this.capacidadPasajeros= capacidadPasajeros;
    }

    public double getAltitudCrucero(){
        return this.altitudCrucero;
    }

    public void setAltitudCrucero(double altitudCrucero){
        this.altitudCrucero= altitudCrucero;
    }
}

