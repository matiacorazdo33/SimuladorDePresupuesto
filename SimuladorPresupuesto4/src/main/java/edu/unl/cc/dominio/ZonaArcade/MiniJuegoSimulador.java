package edu.unl.cc.dominio.ZonaArcade;


import edu.unl.cc.dominio.Presupuesto;
import edu.unl.cc.dominio.Usuario;
import edu.unl.cc.vista.ZonaArcade.MiniJuegoSimuladorVista;

import java.util.Scanner;

public class MiniJuegoSimulador extends Juego {

    public MiniJuegoSimulador() {
        super("Simulador de Riesgos Financieros");
    }

    public void jugar(Scanner teclado, Usuario usuario) {
        MiniJuegoSimuladorVista vista = new MiniJuegoSimuladorVista(teclado);
        iniciarJuego();

        Presupuesto p = usuario.getPresupuesto();
        double saldoActual = usuario.verSaldo();
        double gastoMensual = p.getGastoActual();

        vista.mostrarIntroduccion(gastoMensual);
        double ahorroMensual = vista.leerAhorroMensual();

        double gastoTotal = gastoMensual * 3;
        double ahorroTotal = ahorroMensual * 3;
        double saldoFuturo = saldoActual + ahorroTotal - gastoTotal;

        vista.mostrarResultadoSimulacion(saldoActual, gastoTotal, ahorroTotal, saldoFuturo);

        boolean exito;

        if (saldoFuturo > saldoActual * 1.1) {
            vista.mostrarResultadoExcelente();
            exito = true;
        } else if (saldoFuturo > 0) {
            vista.mostrarResultadoEstable();
            exito = false;
        } else {
            vista.mostrarResultadoCritico();
            exito = false;
        }

        String recompensa = exito ?
                "400 Puntos de Experiencia - Gran visión financiera" :
                "150 Puntos de Experiencia (por intentarlo)";

        mostrarResultados(exito, recompensa);
        usuario.ganarPuntos(exito ? 400 : 150);
    }
}