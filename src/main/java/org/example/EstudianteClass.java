package org.example;

public class EstudianteClass {

    // ---------- ENUNCIADO: Atributos ----------
    // Datos del estudiante (privados para protegerlos)
    private String nombre;                  // Nombre del estudiante
    private int edad;                       // Edad del estudiante
    private String id;                      // Identificación
    private double[] notas;                 // Array de 5 notas


    // ---------- ENUNCIADO: Constructor (nombre, edad, ID) ----------
    // Crea un estudiante sin notas (todas a 0)
    public EstudianteClass(String nombre, int edad, String id) {
        this.nombre = nombre;
        this.edad = edad;
        this.id = id;

        this.notas = new double[5];         // Se inicializan 5 notas en 0
    }


    // ---------- ENUNCIADO: Constructor con todos los atributos ----------
    public EstudianteClass(String nombre, int edad, String id, double[] notas) {
        this.nombre = nombre;
        this.edad = edad;
        this.id = id;

        // Validación: el array debe tener exactamente 5 notas
        if (notas.length == 5) {
            this.notas = notas;
        } else {
            System.out.println("El array debe contener 5 notas. Se asignará un array vacío.");
            this.notas = new double[5];
        }
    }


    // ---------- ENUNCIADO: agregarNota() ----------
    // Añade una nota en una posición específica
    public void agregarNota(int posicion, double nota) {

        // Validación: posición válida y nota válida
        if (posicion < 0 || posicion >= 5) {
            System.out.println("Posición inválida. Debe ser entre 0 y 4.");
            return;
        }
        if (nota < 0 || nota > 10) {
            System.out.println("La nota debe estar entre 0 y 10.");
            return;
        }

        this.notas[posicion] = nota;
    }


    // ---------- ENUNCIADO: calcularPromedio() ----------
    // Calcula el promedio de las 5 notas
    public double calcularPromedio() {
        double suma = 0;

        for (int i = 0; i < 5; i++) {
            suma += this.notas[i];
        }

        return suma / 5;
    }


    // ---------- ENUNCIADO: obtenerNotaMaxima() ----------
    public double obtenerNotaMaxima() {
        double max = this.notas[0];

        for (int i = 1; i < 5; i++) {
            if (this.notas[i] > max) {
                max = this.notas[i];
            }
        }

        return max;
    }


    // ---------- ENUNCIADO: obtenerNotaMinima() ----------
    public double obtenerNotaMinima() {
        double min = this.notas[0];

        for (int i = 1; i < 5; i++) {
            if (this.notas[i] < min) {
                min = this.notas[i];
            }
        }

        return min;
    }


    // ---------- ENUNCIADO: estaAprobado() ----------
    // Devuelve true si el promedio es >= 6.0
    public boolean estaAprobado() {
        return this.calcularPromedio() >= 6.0;
    }


    // ---------- ENUNCIADO: mostrarBoletin() ----------
    // Muestra todas las notas y el promedio
    public void mostrarBoletin() {
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Edad: " + this.edad);
        System.out.println("ID: " + this.id);

        System.out.print("Notas: ");
        for (int i = 0; i < 5; i++) {
            System.out.print(this.notas[i] + " ");
        }

        System.out.println("\nPromedio: " + this.calcularPromedio());
        System.out.println("Nota máxima: " + this.obtenerNotaMaxima());
        System.out.println("Nota mínima: " + this.obtenerNotaMinima());
        System.out.println("¿Aprobado? " + this.estaAprobado());
        System.out.println("-----------------------------------------");
    }
}

