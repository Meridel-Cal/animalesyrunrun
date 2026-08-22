package com.sistema.transporte;

public class Automovil extends VehiculoTerrestre {
    private int capacidadPasajeros;
    private String tipoCombustible; // "Gasolina", "Diésel", "Eléctrico", etc.

    public Automovil(String marca, int velocidadMaxima, int capacidadPasajeros, String tipoCombustible) {
        super(marca, velocidadMaxima); // Inicializa lo que pertenece al padre (Vehiculo)
        this.capacidadPasajeros = capacidadPasajeros;
        this.tipoCombustible = tipoCombustible;
    }

    @Override
    public void moverse() {
        System.out.println("El automóvil " + marca + " circula por la carretera.");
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

    public String getTipoCombustible(){
        return this.tipoCombustible;
    }

    public void setTipoCombustible(String tipoCombustible){
        this.tipoCombustible = tipoCombustible;
    }


    @Override
    public String toString() {
        return "Automovil [Marca: " + marca + ", Velocidad: " + velocidadMaxima + " km/h, Capacidad de pasajeros: " + capacidadPasajeros+ " , Tipo de combustible: " + tipoCombustible + "]";
    }
}

