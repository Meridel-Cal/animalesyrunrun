package com.sistema.transporte;

public abstract class VehiculoMarino extends Vehiculo {
    private double profundidadMaxima;

    public VehiculoMarino(String marca, int velocidadMaxima) {
        super(marca, velocidadMaxima);
    }

    public double getProfundidadMaxima(){
        return this.profundidadMaxima;
    }

    public void setProfundidadMaxima(double profundidadMaxima){
        this.profundidadMaxima = profundidadMaxima;
    }

}
