// Archivo: Main.java (Ejemplo de Polimorfismo)
package com.smartzoo;

public class Main {
    public static void main(String[] args) {
        // Creamos objetos usando el tipo de la clase padre (Polimorfismo)
        Animal simba = new Leon("Simba", 5, "Dorado");
        Animal flipper = new Delfin("Flipper", 4, 15.0);

        // Arreglo de tipo Animal que almacena comportamientos diversos
        Animal[] zoológico = { simba, flipper };

        // Iteramos y ejecutamos el método desplazarse()
        for (Animal a : zoológico) {
            a.desplazarse(); // Cada objeto responde de forma diferente al mismo mensaje
        }
    }
}

