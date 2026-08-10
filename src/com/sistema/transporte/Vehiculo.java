package com.sistema.transporte;

public abstract class Vehiculo {
    private int capacidadPasajeros;
    private double nivelCombustible;

    protected String marca;
    protected int velocidadMaxima;

    public Vehiculo(String marca, int velocidadMaxima) {
        this.marca = marca;
        this.velocidadMaxima = velocidadMaxima;
    }

    // Método abstracto para polimorfismo
    public abstract void moverse();

    public int getCapacidadPasajeros(){
        return this.capacidadPasajeros;
    }

    public void setNivelCombustible(double nivelCombustible){
        this.nivelCombustible = nivelCombustible;
    }
}

