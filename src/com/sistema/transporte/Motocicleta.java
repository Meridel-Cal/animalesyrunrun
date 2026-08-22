package com.sistema.transporte;

public class Motocicleta extends VehiculoTerrestre {
    private int cilindrada; // en cc, ej: 150, 250, 600
    private boolean tieneSidecar;

    public Motocicleta(String marca, int velocidadMaxima, int cilindrada, boolean tieneSidecar) {
        super(marca, velocidadMaxima); // Inicializa lo que pertenece al padre (Vehiculo)
        this.cilindrada = cilindrada;
        this.tieneSidecar = tieneSidecar;
    }

    @Override
    public void moverse() {
        System.out.println("La motocicleta " + marca + " circula por la carretera.");
    }

    public int getCilindrada(){
        return this.cilindrada;
    }

    public void setCilindrada(int cilindrada){
        this.cilindrada= cilindrada;
    }

    public boolean getTieneSidecar(){
        return this.tieneSidecar;
    }

    public void setTieneSidecar(boolean tieneSidecar){
        this.tieneSidecar = tieneSidecar;
    }

    @Override
    public String toString() {
        return "Motocicleta [Marca: " + marca + ", Velocidad: " + velocidadMaxima + " km/h, Cilindrada: " + cilindrada+ " , Tiene Sidecar: " + tieneSidecar + "]";
    }
}

