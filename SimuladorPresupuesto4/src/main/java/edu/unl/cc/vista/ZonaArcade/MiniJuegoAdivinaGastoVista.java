package edu.unl.cc.vista.ZonaArcade;
import java.util.Scanner;

public class MiniJuegoAdivinaGastoVista {

    private final Scanner teclado;

    public MiniJuegoAdivinaGastoVista(Scanner teclado) {
        this.teclado = teclado;
    }

    public void mostrarSinGastos() {
        System.out.println("❌ Aún no tienes gastos registrados.");
        System.out.println("Registra algunos gastos para poder jugar este minijuego.");
    }

    public void mostrarPregunta(String categoria) {
        System.out.println("🎯 Recuerda tu gasto en: **" + categoria + "**");
        System.out.println("¿Cuánto dinero gastaste exactamente en esa compra?");
        System.out.print("Ingresa el monto ($): ");
    }

    public void mostrarMontoReal(double montoReal) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("Monto real gastado : $" + montoReal);
    }

    public void mostrarResultadoExacto() {
        System.out.println("✅ ¡Impresionante! Tienes excelente memoria financiera.");
    }

    public void mostrarResultadoCercano() {
        System.out.println("⚠️  Bastante cerca... Casi lo logras.");
    }

    public void mostrarResultadoLejos() {
        System.out.println("❌ Estás bastante lejos. ¡Debes prestar más atención a tus gastos!");
    }

    public double leerEstimacion() {
        return teclado.nextDouble();
    }
}