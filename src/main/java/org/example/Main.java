package org.example;

public class Main {
    public static void main(String[] args) {

        // ---------- ENUNCIADO: Crear 3 estudiantes ----------
        EstudianteClass e1 = new EstudianteClass("Ana", 18, "ID001");
        EstudianteClass e2 = new EstudianteClass("Luis", 20, "ID002");
        EstudianteClass e3 = new EstudianteClass("Maria", 19, "ID003");

        // Agregar notas a mano
        e1.agregarNota(0, 8);
        e1.agregarNota (1, 7);
        e1.agregarNota(2, 6);
        e1.agregarNota(3, 9);
        e1.agregarNota(4, 8);

        e2.agregarNota(0, 5);
        e2.agregarNota(1, 4);
        e2.agregarNota(2, 6);
        e2.agregarNota(3, 3);
        e2.agregarNota(4, 5);

        e3.agregarNota(0, 10);
        e3.agregarNota(1, 9);
        e3.agregarNota(2, 8);
        e3.agregarNota(3, 9.5);
        e3.agregarNota(4, 10);


        // ---------- ENUNCIADO: Mostrar boletines ----------
        System.out.println("BOLETINES DE LOS ESTUDIANTES:");
        e1.mostrarBoletin();
        e2.mostrarBoletin();
        e3.mostrarBoletin();
    }
}
