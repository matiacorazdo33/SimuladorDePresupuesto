package edu.unl.cc.dominio.ZonaArcade;

import edu.unl.cc.dominio.Usuario;
import edu.unl.cc.dominio.Transaccion;
import edu.unl.cc.dominio.Gasto;
import edu.unl.cc.vista.ZonaArcade.MiniJuegoRetosVista;

import java.util.Scanner;

public class MiniJuegoRetos extends Juego {

    public MiniJuegoRetos() {
        super("Desafíos Conductuales");
    }

    public void jugar(Scanner teclado, Usuario usuario) {
        MiniJuegoRetosVista vista = new MiniJuegoRetosVista();
        iniciarJuego();

        vista.mostrarDescripcionReto();

        boolean cumplioReto = verificarReto(usuario);

        if (cumplioReto) {
            vista.mostrarRetoExitoso();
        } else {
            vista.mostrarRetoFallido();
        }

        String recompensa = cumplioReto ?
                "350 Puntos de Experiencia por Disciplina" :
                "100 Puntos de Experiencia (por intentarlo)";

        mostrarResultados(cumplioReto, recompensa);
        usuario.ganarPuntos(cumplioReto ? 350 : 100);
    }

    private boolean verificarReto(Usuario usuario) {
        for (Transaccion t : usuario.getPresupuesto().getTransacciones()) {
            if (t instanceof Gasto) {
                Gasto gasto = (Gasto) t;
                if (gasto.getCategoria().equalsIgnoreCase("Comida Rápida") ||
                        gasto.getCategoria().toLowerCase().contains("comida rapida") ||
                        gasto.getCategoria().toLowerCase().contains("fast food")) {
                    return false;
                }
            }
        }
        return true;
    }
}