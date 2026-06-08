package edu.unl.cc.vista.ZonaArcade;
import java.util.Scanner;

public class TiendaArcadeVista {

    private final Scanner teclado;

    public TiendaArcadeVista(Scanner teclado) {
        this.teclado = teclado;
    }

    public void mostrarMenu(int xp, int vidas) {
        System.out.println("\n--- 🛒 TIENDA ARCADE: MEJORAS ---");
        System.out.println("💰 Tus Puntos: " + xp + " XP | ❤️ Vidas: x" + vidas);
        System.out.println("---------------------------------");
        System.out.println("1. ❤️ Comprar Vidas Extras (Costo: 200 XP c/u)");
        System.out.println("2. 🏙️ +$5000 Presupuesto Inicial para Ciudad del Ahorro (Costo: 400 XP)");
        System.out.println("3. ↩️ Volver al Menú Arcade");
        System.out.print("Seleccione una opción de compra: ");
    }

    public void mostrarSalida() {
        System.out.println("Saliendo de la tienda...");
    }

    public void mostrarOpcionInvalida() {
        System.out.println("❌ Opción inválida en la tienda.");
    }

    public void pedirCantidadVidas() {
        System.out.print("¿Cuántas vidas deseas adquirir?: ");
    }

    public void mostrarCantidadInvalida() {
        System.out.println("❌ Cantidad no válida.");
    }

    public void mostrarXpInsuficiente() {
        System.out.println("❌ XP Insuficiente.");
    }

    public void mostrarCompraVidasExitosa(int cantidad) {
        System.out.println("🛒 ¡Compra exitosa! Has adquirido " + cantidad + " vida(s).");
    }

    public void mostrarCompraPresupuestoExitosa(int nuevoXp) {
        System.out.println("🛒 ¡Compra exitosa! Has comprado +$5000 de presupuesto inicial para Ciudad del Ahorro.");
        System.out.println("💰 Nuevo balance de puntos: " + nuevoXp + " XP");
    }

    public void mostrarXpInsuficientePresupuesto() {
        System.out.println("❌ XP Insuficiente para comprar esta ventaja.");
    }

    public int leerOpcion() {
        return teclado.nextInt();
    }
}