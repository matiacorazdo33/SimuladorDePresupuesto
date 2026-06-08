package edu.unl.cc.dominio.ZonaArcade;


import edu.unl.cc.dominio.Usuario;
import edu.unl.cc.vista.ZonaArcade.ZonaArcadeVista;

import java.util.Scanner;

public class ZonaArcade {

    private final ZonaArcadeVista vista;
    private final Scanner teclado;
    private final Usuario usuario;

    public ZonaArcade(Scanner teclado, Usuario usuario) {
        this.teclado = teclado;
        this.usuario = usuario;
        this.vista = new ZonaArcadeVista(teclado);
    }

    public void iniciar() {
        int opArcade = 0;
        do {
            vista.mostrarMenuPrincipal(usuario.getPuntosExperiencia(), usuario.getVidasJuegoPrincipal());
            opArcade = vista.leerOpcion();

            switch (opArcade) {
                case 1:
                    menuMinijuegos();
                    break;
                case 2:
                    menuJuegosPrincipales();
                    break;
                case 3:
                    menuTiendaArcade();
                    break;
                case 4:
                    vista.mostrarSalidaArcade();
                    break;
                default:
                    vista.mostrarOpcionInvalidaArcade();
            }
        } while (opArcade != 4);
    }

    private void menuMinijuegos() {
        int opMini = 0;
        do {
            vista.mostrarMenuMinijuegos(usuario.getPuntosExperiencia(), usuario.getVidasJuegoPrincipal());
            opMini = vista.leerOpcion();

            switch (opMini) {
                case 1:
                    new MiniJuegoQuizFinanciero().jugar(teclado, usuario);
                    break;
                case 2:
                    new MiniJuegoAdivinaGasto().jugar(teclado, usuario);
                    break;
                case 3:
                    new MiniJuegoSimulador().jugar(teclado, usuario);
                    break;
                case 4:
                    new MiniJuegoRetos().jugar(teclado, usuario);
                    break;
                case 5:
                    new MiniJuegoAhorro().jugar(teclado, usuario);
                    break;
                case 6:
                    vista.mostrarSalidaMinijuegos();
                    break;
                default:
                    vista.mostrarOpcionInvalida();
            }
        } while (opMini != 6);
    }

    private void menuJuegosPrincipales() {
        int opJuego = 0;
        do {
            vista.mostrarMenuJuegosPrincipales(usuario.getPuntosExperiencia(), usuario.getVidasJuegoPrincipal());
            opJuego = vista.leerOpcion();

            switch (opJuego) {
                case 1:
                    new JuegoCiudadAhorro().jugar(usuario, teclado);
                    break;
                case 2:
                    new JuegoLaberintoDeudas().jugar(usuario, teclado);
                    break;
                case 3:
                    vista.mostrarSalidaJuegosPrincipales();
                    break;
                default:
                    vista.mostrarOpcionInvalida();
            }
        } while (opJuego != 3);
    }

    private void menuTiendaArcade() {
        new TiendaArcade(teclado, usuario).mostrarMenu();
    }
}