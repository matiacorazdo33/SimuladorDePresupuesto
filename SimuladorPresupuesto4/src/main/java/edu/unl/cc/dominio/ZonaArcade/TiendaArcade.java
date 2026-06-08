package edu.unl.cc.dominio.ZonaArcade;

import edu.unl.cc.dominio.Usuario;
import edu.unl.cc.vista.ZonaArcade.TiendaArcadeVista;

import java.util.Scanner;

public class TiendaArcade {

    private final TiendaArcadeVista vista;
    private final Usuario usuario;

    public TiendaArcade(Scanner teclado, Usuario usuario) {
        this.vista = new TiendaArcadeVista(teclado);
        this.usuario = usuario;
    }

    public void mostrarMenu() {
        int opTienda = 0;
        do {
            vista.mostrarMenu(usuario.getPuntosExperiencia(), usuario.getVidasJuegoPrincipal());
            opTienda = vista.leerOpcion();

            switch (opTienda) {
                case 1:
                    procesarCompraVidas();
                    break;
                case 2:
                    procesarCompraPresupuesto();
                    break;
                case 3:
                    vista.mostrarSalida();
                    break;
                default:
                    vista.mostrarOpcionInvalida();
            }
        } while (opTienda != 3);
    }

    private void procesarCompraVidas() {
        vista.pedirCantidadVidas();
        int cantidad = vista.leerOpcion();
        int costoTotal = cantidad * 200;

        if (cantidad <= 0) {
            vista.mostrarCantidadInvalida();
        } else if (usuario.getPuntosExperiencia() >= costoTotal) {
            usuario.ganarPuntos(-costoTotal);
            usuario.adicionarVidas(cantidad);
            vista.mostrarCompraVidasExitosa(cantidad);
        } else {
            vista.mostrarXpInsuficiente();
        }
    }

    private void procesarCompraPresupuesto() {
        int costo = 400;
        if (usuario.getPuntosExperiencia() >= costo) {
            usuario.ganarPuntos(-costo);
            usuario.incrementarBonoCiudadAhorro(5000.0);
            vista.mostrarCompraPresupuestoExitosa(usuario.getPuntosExperiencia());
        } else {
            vista.mostrarXpInsuficientePresupuesto();
        }
    }
}