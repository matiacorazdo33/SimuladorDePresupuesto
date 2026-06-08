package edu.unl.cc.dominio.ZonaArcade;

import edu.unl.cc.dominio.Usuario;
import edu.unl.cc.dominio.Transaccion;
import edu.unl.cc.dominio.Gasto;
import edu.unl.cc.vista.ZonaArcade.MiniJuegoAdivinaGastoVista;

import java.util.ArrayList;
import java.util.List;          // ← añadir este import
import java.util.Scanner;

public class MiniJuegoAdivinaGasto extends Juego {

    public MiniJuegoAdivinaGasto() {
        super("Adivina el Gasto");
    }

    public void jugar(Scanner teclado, Usuario usuario) {
        MiniJuegoAdivinaGastoVista vista = new MiniJuegoAdivinaGastoVista(teclado);
        iniciarJuego();

        // ✅ Sin cast inseguro
        List<Transaccion> transacciones = usuario.getPresupuesto().getTransacciones();

        ArrayList<Gasto> gastos = new ArrayList<>();
        for (Transaccion t : transacciones) {
            if (t instanceof Gasto) {
                gastos.add((Gasto) t);
            }
        }

        if (gastos.isEmpty()) {
            vista.mostrarSinGastos();
            return;
        }

        Gasto gastoSeleccionado = gastos.get((int) (Math.random() * gastos.size()));

        vista.mostrarPregunta(gastoSeleccionado.getCategoria());
        double estimacion = vista.leerEstimacion();

        double montoReal = gastoSeleccionado.getMonto();
        double diferencia = Math.abs(montoReal - estimacion);

        vista.mostrarMontoReal(montoReal);

        boolean exito;

        if (diferencia <= 0.50) {
            vista.mostrarResultadoExacto();
            exito = true;
        } else if (diferencia <= 3.0) {
            vista.mostrarResultadoCercano();
            exito = false;
        } else {
            vista.mostrarResultadoLejos();
            exito = false;
        }

        String recompensa = exito ? "250 Puntos de Experiencia" : "80 Puntos de Experiencia (por intentarlo)";
        mostrarResultados(exito, recompensa);

        usuario.ganarPuntos(exito ? 250 : 80);
    }
}