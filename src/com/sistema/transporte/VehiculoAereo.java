package com.sistema.transporte;

public abstract class VehiculoAereo extends Vehiculo {
    private int numeroTurbinas;

    public VehiculoAereo(String marca, int velocidadMaxima) {
        super(marca, velocidadMaxima);
    }

    public double getnumeroTurbinas(){
        return this.numeroTurbinas;
    }

    public void setNumeroTurbinas(int numeroTurbinas){
        this.numeroTurbinas = numeroTurbinas;
    }
}
