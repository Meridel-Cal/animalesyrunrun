package com.sistema.transporte;

public class Main {
    public static void main(String[] args) {
        // Creamos una lista de vehículos usando el tipo base (Polimorfismo)
        Vehiculo[] flota = {
                new Automovil("Toyota", 200, 5, "Gasolina"),
                new Avion("Boeing", 900, 5, 15.5),
                new Submarino("Seawolf", 40, 500.0, 90)
        };
        // Ejecución polimórfica
        for (Vehiculo v : flota) {
            v.moverse();
            System.out.println(v); // <-- esto ejecuta el toString() de cada clase automáticamente
            System.out.println();
        }
    }
}

