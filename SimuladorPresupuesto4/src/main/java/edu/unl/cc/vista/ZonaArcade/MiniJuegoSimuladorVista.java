package edu.unl.cc.vista.ZonaArcade;
import java.util.Scanner;

public class MiniJuegoSimuladorVista {

    private final Scanner teclado;

    public MiniJuegoSimuladorVista(Scanner teclado) {
        this.teclado = teclado;
    }

    public void mostrarIntroduccion(double gastoMensual) {
        System.out.println("📊 Vamos a simular tu futuro financiero en los próximos 3 meses.\n");
        System.out.println("Tu gasto mensual actual es: $" + gastoMensual);
        System.out.print("¿Cuánto crees que puedes ahorrar mensualmente? ($): ");
    }

    public void mostrarResultadoSimulacion(double saldoActual, double gastoTotal, double ahorroTotal, double saldoFuturo) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("RESULTADO DE LA SIMULACIÓN (3 MESES)");
        System.out.println("Saldo inicial: $" + saldoActual);
        System.out.println("Gasto total estimado: $" + gastoTotal);
        System.out.println("Ahorro total estimado: $" + ahorroTotal);
        System.out.println("Saldo proyectado: $" + String.format("%.2f", saldoFuturo));
    }

    public void mostrarResultadoExcelente() {
        System.out.println("\n✅ ¡Excelente! Tu planificación financiera es sólida.");
    }

    public void mostrarResultadoEstable() {
        System.out.println("\n⚠️  Estás estable, pero puedes mejorar reduciendo gastos o aumentando ahorro.");
    }

    public void mostrarResultadoCritico() {
        System.out.println("\n❌ ¡Alerta! En 3 meses estarías en números rojos.");
        System.out.println("Debes tomar medidas urgentes.");
    }

    public double leerAhorroMensual() {
        return teclado.nextDouble();
    }
}