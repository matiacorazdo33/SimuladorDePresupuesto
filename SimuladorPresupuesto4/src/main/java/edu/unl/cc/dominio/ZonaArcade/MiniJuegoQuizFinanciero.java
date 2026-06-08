package edu.unl.cc.dominio.ZonaArcade;

import edu.unl.cc.dominio.Usuario;
import edu.unl.cc.vista.ZonaArcade.MiniJuegoQuizFinancieroVista;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class MiniJuegoQuizFinanciero extends Juego {

    private ArrayList<Pregunta> listaPreguntas;

    public MiniJuegoQuizFinanciero() {
        super("Quiz Financiero");
        this.listaPreguntas = new ArrayList<>();
    }

    public void jugar(Scanner teclado, Usuario usuario) {
        MiniJuegoQuizFinancieroVista vista = new MiniJuegoQuizFinancieroVista(teclado);
        iniciarJuego();

        int correctas = 0;
        int total = listaPreguntas.size();

        Collections.shuffle(listaPreguntas);
        vista.mostrarInstrucciones();

        for (Pregunta p : listaPreguntas) {
            vista.mostrarSeparador();
            vista.mostrarPregunta(p);
            String respuesta = vista.leerRespuesta();

            if (p.verificarRespuesta(respuesta)) {
                vista.mostrarCorrecto();
                correctas++;
            } else {
                vista.mostrarIncorrecto(p.getRespuestaCorrecta());
            }
        }

        double porcentaje = (double) correctas / total * 100;
        boolean gano = correctas >= total * 0.7;

        String mensaje = correctas + "/" + total + " correctas (" + String.format("%.1f", porcentaje) + "%)";
        mostrarResultados(gano, mensaje + " - " + (gano ? "¡Gran conocimiento financiero!" : "Sigue aprendiendo"));
    }
}