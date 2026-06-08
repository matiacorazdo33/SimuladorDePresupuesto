package edu.unl.cc.vista.ZonaArcade;
import java.util.Scanner;

public class MiniJuegoAhorroVista {

    private final Scanner teclado;

    public MiniJuegoAhorroVista(Scanner teclado) {
        this.teclado = teclado;
    }

    public void mostrarSaldoActual(double saldo, double meta) {
        System.out.println("💰 Tu saldo actual es: $" + saldo);
        System.out.println("El objetivo de este desafío es ahorrar al menos $" + meta + " adicionales.");
        System.out.println("Simula cuánto tendrías ahorrado al final de la semana:");
        System.out.print("\nIngresa tu saldo proyectado ($): ");
    }

    public void mostrarResultadoExito() {
        System.out.println("✅ ¡Excelente planificación! Lograste superar la meta de ahorro.");
    }

    public void mostrarResultadoFallo() {
        System.out.println("❌ No alcanzaste la meta de ahorro esta vez.");
        System.out.println("Tip: Intenta reducir gastos innecesarios para lograr tus objetivos.");
    }

    public double leerSaldoProyectado() {
        return teclado.nextDouble();
    }
}