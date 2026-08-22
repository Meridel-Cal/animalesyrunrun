package com.sistema.transporte;

public class Submarino extends VehiculoAcuatico {

    private double profundidadMaxima; // en metros
    private int autonomiaDias; // cuántos días puede estar sumergido

    public Submarino(String marca, int velocidadMaxima, double profundidadMaxima, int autonomiaDias) {
        super(marca, velocidadMaxima); // Inicializa lo que pertenece al padre (Vehiculo)
        this.profundidadMaxima = profundidadMaxima;
        this.autonomiaDias = autonomiaDias;
    }

    @Override
    public void moverse() {
        System.out.println("El submarino " + marca + " hace glu glu glu en el mar.");
    }

    public double getProfundidadMaxima() {
        return this.profundidadMaxima;
    }

    public void setProfundidadMaxima(double profundidadMaxima) {
        this.profundidadMaxima = profundidadMaxima;
    }

    public int getAutonomiaDias() {
        return this.autonomiaDias;
    }

    public void setAutonomiaDias(int autonomiaDias) {
        this.autonomiaDias = autonomiaDias;
    }

    @Override
    public String toString() {
        return "Submarino [Marca: " + marca + ", Velocidad: " + velocidadMaxima + " km/h, Profundidad maxima: " + profundidadMaxima+ " , Autonomia en dias: " + autonomiaDias + "]";
    }
}

