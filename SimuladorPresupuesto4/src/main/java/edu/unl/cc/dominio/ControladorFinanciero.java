package edu.unl.cc.dominio;

import edu.unl.cc.dominio.Usuario;
import edu.unl.cc.dominio.Presupuesto;
import edu.unl.cc.dominio.Transaccion;
import edu.unl.cc.dominio.ZonaArcade.ZonaArcade;
import edu.unl.cc.vista.ControladorFinancieroVista;

import java.io.Console;
import java.util.List;
import java.util.Scanner;

public class ControladorFinanciero {

    private final Scanner teclado;
    private final Console consola;
    private final ControladorFinancieroVista vista;
    private Usuario usuario;

    public ControladorFinanciero() {
        this.teclado = new Scanner(System.in);
        this.consola = System.console();
        this.vista = new ControladorFinancieroVista(teclado, consola);
    }

    public void iniciarEcosistema() {
        vista.mostrarBienvenida();
        registrarNuevoUsuario();

        int intentosMaximos = 3;
        boolean accesoConcedido = false;

        for (int intento = 1; intento <= intentosMaximos; intento++) {
            vista.mostrarIntentoAcceso(intento, intentosMaximos);
            if (autenticarAcceso()) {
                accesoConcedido = true;
                break;
            } else {
                vista.mostrarCredencialesInvalidas(intento < intentosMaximos);
            }
        }

        if (accesoConcedido) {
            vista.mostrarAccesoConcedido(usuario.getNombre());
            desplegarMenuOperaciones();
        } else {
            vista.mostrarBloqueoSistema();
        }

        teclado.close();
    }

    private void registrarNuevoUsuario() {
        String nombre = vista.leerNombre();
        String correo = vista.leerCorreo();
        String contrasena = vista.leerContrasena();
        double saldoInicial = vista.leerSaldoInicial();
        double limitePresupuesto = vista.leerLimitePresupuesto();

        this.usuario = new Usuario(nombre, correo, contrasena, limitePresupuesto, saldoInicial);
        vista.mostrarUsuarioCreado(usuario.getNombre());
    }

    private boolean autenticarAcceso() {
        String identificador = vista.leerIdentificador();
        String contrasena = vista.leerContrasenaLogin();
        return usuario.IniciarSesion(identificador, contrasena);
    }

    private void desplegarMenuOperaciones() {
        int opcion = 0;
        do {
            vista.mostrarMenuPrincipal();
            opcion = vista.leerOpcion();
            procesarOpcion(opcion);
        } while (opcion != 6); // ← ahora es 6
    }

    private void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                double mIngreso = vista.leerMontoIngreso();
                String fIngreso = vista.leerFechaIngreso();
                String cIngreso = vista.leerCategoriaIngreso();
                String fuIngreso = vista.leerFuenteIngreso();
                usuario.RegistrarIngreso(mIngreso, fIngreso, cIngreso, fuIngreso);
                vista.mostrarIngresoRegistrado();
                break;

            case 2:
                double mGasto = vista.leerMontoGasto();
                String fGasto = vista.leerFechaGasto();
                String cGasto = vista.leerCategoriaGasto();
                String pGasto = vista.leerPrioridadGasto();
                usuario.RegistrarGasto(mGasto, fGasto, cGasto, pGasto);
                vista.mostrarGastoRegistrado();
                break;

            case 3:
                List<Transaccion> lista = usuario.getPresupuesto().getTransacciones();
                vista.mostrarSaldo(usuario.verSaldo(), usuario.getPuntosExperiencia());
                vista.mostrarHistorialTransacciones(lista);
                break;

            case 4:
                Presupuesto p = usuario.getPresupuesto();
                vista.mostrarPresupuesto(
                        p.getLimiteMensual(),
                        p.getGastoActual(),
                        p.calcularRestante(),
                        p.verificarLimite()
                );
                break;

            case 5:
                new ZonaArcade(teclado, usuario).iniciar(); // ← Zona Arcade
                break;

            case 6:
                vista.mostrarSalida();
                break;

            default:
                vista.mostrarOpcionInvalida();
                break;
        }
    }
}