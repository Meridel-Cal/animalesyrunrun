package com.sistema.transporte;

public class Helicoptero extends VehiculoAereo {

    private int numeroRotores;
    private double capacidadCarga; // en kg

    public Helicoptero(String marca, int velocidadMaxima, int numeroRotores, double capacidadCarga) {
        super(marca, velocidadMaxima); // Inicializa lo que pertenece al padre (Vehiculo)
        this.numeroRotores = numeroRotores;
        this.capacidadCarga = capacidadCarga;
    }

    @Override
    public void moverse() {
        System.out.println("El helicoptero " + marca + " vuela como una mariposa");
    }

    public int getNumeroRotores(){
        return this.numeroRotores;
    }

    public void setNumeroRotores(int numeroRotores) {
        this.numeroRotores = numeroRotores;
    }

    public double getCapacidadCarga(){
        return this.capacidadCarga;
    }

    public void setCapacidadCarga(double capacidadCarga) {
        if (capacidadCarga >= 0) {
            this.capacidadCarga = capacidadCarga;
        } else {
            System.out.println("Error: la capacidad de pasajeros no puede ser negativa.");
        }
    }

    @Override
    public String toString() {
        return "Helicoptero [Marca: " + marca + ", Velocidad: " + velocidadMaxima + " km/h, Numero de rotores: " + numeroRotores+ " , Capacidad de carga: " + capacidadCarga + "]";
    }
}

