package edu.unl.cc.dominio.ZonaArcade;

import edu.unl.cc.dominio.Usuario;
import edu.unl.cc.vista.ZonaArcade.MiniJuegoAhorroVista;

import java.util.Scanner;

public class MiniJuegoAhorro extends Juego {

    private double metaAhorro;

    public MiniJuegoAhorro() {
        super("Desafío de Ahorro");
        this.metaAhorro = 50.0;
    }

    public void jugar(Scanner teclado, Usuario usuario) {
        MiniJuegoAhorroVista vista = new MiniJuegoAhorroVista(teclado);
        iniciarJuego();

        double saldoActual = usuario.verSaldo();

        vista.mostrarSaldoActual(saldoActual, metaAhorro);
        double saldoProyectado = vista.leerSaldoProyectado();

        boolean alcanzoMeta = verificarMeta(saldoActual, saldoProyectado);

        if (alcanzoMeta) {
            vista.mostrarResultadoExito();
        } else {
            vista.mostrarResultadoFallo();
        }

        String recompensa = alcanzoMeta ?
                "300 Puntos de Experiencia + Bono de Ahorro" :
                "120 Puntos de Experiencia (por intentarlo)";

        mostrarResultados(alcanzoMeta, recompensa);
        usuario.ganarPuntos(alcanzoMeta ? 300 : 120);
    }

    public boolean verificarMeta(double saldoInicial, double saldoFinal) {
        return saldoFinal >= (saldoInicial + metaAhorro);
    }
}