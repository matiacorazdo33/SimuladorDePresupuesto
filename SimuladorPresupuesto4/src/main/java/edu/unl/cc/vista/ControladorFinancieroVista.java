package edu.unl.cc.vista;

import edu.unl.cc.dominio.Transaccion;
import edu.unl.cc.dominio.Ingreso;
import edu.unl.cc.dominio.Gasto;
import edu.unl.cc.dominio.Presupuesto;

import java.io.Console;
import java.util.List;
import java.util.Scanner;

public class ControladorFinancieroVista {

    private final Scanner teclado;
    private final Console consola;

    public ControladorFinancieroVista(Scanner teclado, Console consola) {
        this.teclado = teclado;
        this.consola = consola;
    }

    public void mostrarBienvenida() {
        System.out.println("==============================================");
        System.out.println("         SISTEMA DE GESTIÓN FINANCIERA        ");
        System.out.println("==============================================");
    }

    public void mostrarIntentoAcceso(int intento, int maximo) {
        System.out.println("\n--- VALIDACIÓN DE ACCESO (Intento " + intento + " de " + maximo + ") ---");
    }

    public void mostrarAccesoConcedido(String nombre) {
        System.out.println("\n Acceso autorizado. ¡Bienvenido de vuelta!");
    }

    public void mostrarCredencialesInvalidas(boolean hayMasIntentos) {
        System.out.println("Credenciales incorrectas.");
        if (hayMasIntentos) {
            System.out.println("Inténtelo de nuevo.");
        }
    }

    public void mostrarBloqueoSistema() {
        System.out.println("\n=========================================");
        System.out.println("CERRADURA DE SEGURIDAD ACTIVADA");
        System.out.println("Has agotado tus 3 oportunidades permitidas.");
        System.out.println("El sistema se ha bloqueado por protección.");
        System.out.println("=========================================");
        System.out.println("Finalizando ejecución del programa...");
    }

    public void mostrarMenuPrincipal() {
        System.out.println("\n--- MENÚ FINANCIERO PRINCIPAL ---");
        System.out.println("1. Registrar Ingreso");
        System.out.println("2. Registrar Gasto");
        System.out.println("3. Ver Estado del Saldo Real (Historial Separado)");
        System.out.println("4. Ver Estado del Presupuesto Mensual");
        System.out.println("5. Zona Arcade");
        System.out.println("6. Salir");
        System.out.print("Seleccione una opción: ");
    }

    public void mostrarIngresoRegistrado() {System.out.println("¡Ingreso añadido con éxito!");}

    public void mostrarGastoRegistrado() {System.out.println("¡Gasto guardado con éxito!");}

    public void mostrarSaldo(double saldo, int xp) {
        System.out.println("\n=========================================");
        System.out.println("      ESTADO ACTUAL DEL SALDO REAL       ");
        System.out.println("=========================================");
        System.out.println("Saldo Real Disponible Actual: $" + saldo);
        System.out.println("Puntos de Experiencia Totales: " + xp + " XP");
    }

    public void mostrarHistorialTransacciones(List<Transaccion> lista) {
        System.out.println("\n-------- [ HISTORIAL DE INGRESOS ] --------");
        int contIngresos = 0;
        for (Transaccion t : lista) {
            if (t instanceof Ingreso) {
                t.mostrarDetalle();
                contIngresos++;
            }
        }
        if (contIngresos == 0) System.out.println(" No se han registrado ingresos detallados.");

        System.out.println("\n-------- [ HISTORIAL DE GASTOS ] --------");
        int contGastos = 0;
        for (Transaccion t : lista) {
            if (t instanceof Gasto) {
                t.mostrarDetalle();
                contGastos++;
            }
        }
        if (contGastos == 0) System.out.println(" No se han registrado gastos detallados.");
        System.out.println("=========================================");
    }

    public void mostrarPresupuesto(double limite, double gastado, double restante, boolean superado) {
        System.out.println("Límite Mensual de Gastos: $" + limite);
        System.out.println("Total Gastado: $" + gastado);
        System.out.println("Cupo Restante: $" + restante);
        if (superado) {
            System.out.println("¡ALERTA! Has superado el presupuesto.");
        }
    }

    public void mostrarSalida() {
        System.out.println("Saliendo del sistema...");
        System.out.println("¡Gracias por utilizar el gestor financiero!");
    }

    public void mostrarOpcionInvalida() {
        System.out.println("Opción no válida. Intente de nuevo.");
    }

    public void mostrarUsuarioCreado(String nombre) {
        System.out.println("\n¡Cuenta creada con éxito, bienvenido " + nombre + "!");
    }

    // ── Lecturas de registro de usuario ──────────────────────────

    public String leerNombre() {
        System.out.print("Ingrese su Nombre de Usuario: ");
        return teclado.nextLine();
    }

    public String leerCorreo() {
        System.out.print("Ingrese su Correo Electrónico: ");
        return teclado.nextLine();
    }

    public String leerContrasena() {
        if (consola != null) {
            char[] chars = consola.readPassword("Cree una Contraseña de Seguridad (Oculta): ");
            return new String(chars);
        }
        System.out.print("Ingrese su Contraseña (Visible - Entorno sin consola nativa): ");
        return teclado.next();
    }

    public double leerSaldoInicial() {
        System.out.print("¿Cuánto dinero real tiene actualmente en su cuenta/billetera? ($): ");
        return teclado.nextDouble();
    }

    public double leerLimitePresupuesto() {
        System.out.print("Establezca su límite de presupuesto de gastos mensual ($): ");
        double limite = teclado.nextDouble();
        teclado.nextLine();
        return limite;
    }

    // ── Lecturas de autenticación ─────────────────────────────────

    public String leerIdentificador() {
        System.out.print("Ingrese su Usuario o Correo Electrónico: ");
        return teclado.next();
    }

    public String leerContrasenaLogin() {
        if (consola != null) {
            char[] chars = consola.readPassword("Contraseña (Oculta): ");
            return new String(chars);
        }
        System.out.print("Contraseña (Visible en IDE): ");
        return teclado.next();
    }

    // ── Lecturas de transacciones ─────────────────────────────────

    public double leerMontoIngreso() {
        System.out.print("Monto del ingreso ($): ");
        return teclado.nextDouble();
    }

    public String leerFechaIngreso() {
        System.out.print("Ingrese la fecha del registro (ej. DD/MM/AAAA): ");
        return teclado.next();
    }

    public String leerCategoriaIngreso() {
        System.out.print("Categoría (ej. Sueldo, Venta): ");
        return teclado.next();
    }

    public String leerFuenteIngreso() {
        System.out.print("Fuente de procedencia: ");
        return teclado.next();
    }

    public double leerMontoGasto() {
        System.out.print("Monto del gasto ($): ");
        return teclado.nextDouble();
    }

    public String leerFechaGasto() {
        System.out.print("Ingrese la fecha del registro (ej. DD/MM/AAAA): ");
        return teclado.next();
    }

    public String leerCategoriaGasto() {
        System.out.print("Categoría (ej. Comida Rápida): ");
        teclado.nextLine();
        return teclado.nextLine();
    }

    public String leerPrioridadGasto() {
        System.out.print("Prioridad de necesidad: ");
        return teclado.nextLine();
    }

    public int leerOpcion() {
        return teclado.nextInt();
    }

}