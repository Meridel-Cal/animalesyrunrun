package com.sistema.transporte;

public abstract class VehiculoTerrestre extends Vehiculo {
    private int numeroRuedas;

    public VehiculoTerrestre(String marca, int velocidadMaxima) {
        super(marca, velocidadMaxima);
    }

    public int getNumeroRuedas(){
        return this.numeroRuedas;
    }

    public void setNumeroRuedas(int numeroRuedas){
        this.numeroRuedas = numeroRuedas;
    }
}
