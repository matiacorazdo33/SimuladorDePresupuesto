package edu.unl.cc.vista.ZonaArcade;
import java.util.Scanner;

public class ZonaArcadeVista {

    private final Scanner teclado;

    public ZonaArcadeVista(Scanner teclado) {
        this.teclado = teclado;
    }

    public void mostrarMenuPrincipal(int xp, int vidas) {
        System.out.println("\n=========================================");
        System.out.println("🕹️        BIENVENIDO A LA ZONA ARCADE     🎮");
        System.out.println("=========================================");
        System.out.println("💰 Tus Puntos: " + xp + " XP | ❤️ Vidas: x" + vidas);
        System.out.println("-----------------------------------------");
        System.out.println("1. 🎲 INGRESAR A LOS MINIJUEGOS (Rápidos)");
        System.out.println("2. 🏙️ INGRESAR A LOS JUEGOS PRINCIPALES (Supervivencia)");
        System.out.println("3. 🛒 TIENDA ARCADE (Canjear XP por Vidas)");
        System.out.println("4. ↩️ Volver al Menú Principal Financiero");
        System.out.print("Seleccione una opción: ");
    }

    public void mostrarMenuMinijuegos(int xp, int vidas) {
        System.out.println("\n--- 🎲 SUBMENÚ: MINIJUEGOS RÁPIDOS ---");
        System.out.println("💰 Tus Puntos: " + xp + " XP | ❤️ Vidas: x" + vidas);
        System.out.println("-------------------------------------");
        System.out.println("1. Quiz Financiero Teórico");
        System.out.println("2. Adivina mi Gasto");
        System.out.println("3. Simulador de Riesgos Financieros");
        System.out.println("4. Desafío de Retos Conductuales");
        System.out.println("5. Meta de Ahorro Rápido");
        System.out.println("6. ↩️ Volver al Menú Arcade");
        System.out.print("Seleccione un minijuego: ");
    }

    public void mostrarMenuJuegosPrincipales(int xp, int vidas) {
        System.out.println("\n--- 🏙️ SUBMENÚ: JUEGOS DE SUPERVIVENCIA ---");
        System.out.println("💰 Tus Puntos: " + xp + " XP | ❤️ Vidas: x" + vidas);
        System.out.println("-------------------------------------------");
        System.out.println("1. Simulador: Ciudad del Ahorro (Estrategia)");
        System.out.println("2. RPG: El Laberinto de las Deudas (Aventura)");
        System.out.println("3. ↩️ Volver al Menú Arcade");
        System.out.print("Seleccione un juego: ");
    }

    public void mostrarSalidaMinijuegos() {
        System.out.println("Saliendo de minijuegos...");
    }

    public void mostrarSalidaJuegosPrincipales() {
        System.out.println("Saliendo de juegos principales...");
    }

    public void mostrarSalidaArcade() {
        System.out.println("Regresando al menú financiero...");
    }

    public void mostrarOpcionInvalida() {
        System.out.println("❌ Opción inválida.");
    }

    public void mostrarOpcionInvalidaArcade() {
        System.out.println("❌ Opción inválida en la Zona Arcade.");
    }

    public int leerOpcion() {
        return teclado.nextInt();
    }
}