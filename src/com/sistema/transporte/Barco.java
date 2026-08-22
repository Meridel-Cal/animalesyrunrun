package com.sistema.transporte;

public class Barco extends VehiculoAcuatico {

    private int capacidadPasajeros;
    private double calado; // profundidad del casco bajo el agua, en metros

    public Barco(String marca, int velocidadMaxima, int capacidadPasajeros, double calado) {
        super(marca, velocidadMaxima); // Inicializa lo que pertenece al padre (Vehiculo)
        this.capacidadPasajeros = capacidadPasajeros;
        this.calado = calado;
    }

    @Override
    public void moverse() {
        System.out.println("El barco " + marca + " nada como pez.");
    }

    public int getCapacidadPasajeros(){
        return this.capacidadPasajeros;
    }

    public void setCapacidadPasajeros(int capacidadPasajeros) {
        if (capacidadPasajeros >= 0) {
            this.capacidadPasajeros = capacidadPasajeros;
        } else {
            System.out.println("Error: la capacidad de pasajeros no puede ser negativa.");
        }
    }

    public double getCalado(){
        return this.calado;
    }

    public void setCalado(double calado) {
        this.calado = calado;
    }

    @Override
    public String toString() {
        return "Barco [Marca: " + marca + ", Velocidad: " + velocidadMaxima + " km/h, Capacidad de pasajeros: " + capacidadPasajeros+ " , Calado: " + calado + "]";
    }
}

