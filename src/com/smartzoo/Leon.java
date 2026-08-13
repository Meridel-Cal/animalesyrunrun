package com.smartzoo;

public class Leon extends Animal {
    // 1. Atributos privados (Encapsulamiento)
    // nombre y edad ya NO van aquí: ahora viven en Animal como protected y se heredan
    private double peso;
    private String colorMelena;

    // 2. Constructor Vacío
    public Leon() {
        super("Sin nombre", 0); // NUEVO: llama al constructor de Animal para inicializar nombre y edad
        this.peso = 0.0;
        this.colorMelena = "Desconocido";
    }

    // 3. Constructor con Parámetros
    public Leon(String nombre, int edad, double peso, String colorMelena) {
        super(nombre, edad); // NUEVO: hereda de la superclase Animal (antes era this.nombre = nombre; this.edad = edad;)
        this.peso = peso;
        this.colorMelena = colorMelena;
    }

    // 4. Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) {
        if (edad >= 0) { this.edad = edad; }
    }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public String getColorMelena() { return colorMelena; }
    public void setColorMelena(String colorMelena) { this.colorMelena = colorMelena; }

    // 5. Métodos de comportamiento
    public void rugir() {
        System.out.println(nombre + " está rugiendo fuertemente en la sabana.");
    }

    // NUEVO: método abstracto heredado de Animal, obligatorio implementarlo (Polimorfismo)
    @Override
    public void desplazarse() {
        System.out.println(nombre + " corre rápidamente en cuatro patas.");
    }

    // 6. Método toString para ver el estado del objeto
    @Override
    public String toString() {
        return "León [Nombre: " + nombre + ", Edad: " + edad + " años, Peso: " + peso + " kg, Melena: " + colorMelena + "]";
    }
}



