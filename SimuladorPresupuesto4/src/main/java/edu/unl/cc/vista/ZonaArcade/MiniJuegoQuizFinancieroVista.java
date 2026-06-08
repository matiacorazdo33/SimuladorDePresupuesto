package edu.unl.cc.vista.ZonaArcade;

import edu.unl.cc.dominio.ZonaArcade.Pregunta;
import java.util.Scanner;

public class MiniJuegoQuizFinancieroVista {

    private final Scanner teclado;

    public MiniJuegoQuizFinancieroVista(Scanner teclado) {
        this.teclado = teclado;
    }

    public void mostrarInstrucciones() {
        System.out.println("¡Responde con A o B!\n");
    }

    public void mostrarSeparador() {
        System.out.println("=".repeat(60));
    }

    public void mostrarPregunta(Pregunta p) {
        p.mostrarPregunta();
        System.out.print("\nTu respuesta (A/B): ");
    }

    public void mostrarCorrecto() {
        System.out.println("✅ ¡Correcto!\n");
    }

    public void mostrarIncorrecto(String respuestaCorrecta) {
        System.out.println("❌ Incorrecto.");
        System.out.println("La respuesta correcta era: " + respuestaCorrecta + "\n");
    }

    public String leerRespuesta() {
        return teclado.next().trim().toUpperCase();
    }
}