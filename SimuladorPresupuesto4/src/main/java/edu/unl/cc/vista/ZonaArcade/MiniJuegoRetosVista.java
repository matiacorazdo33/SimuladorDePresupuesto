package edu.unl.cc.vista.ZonaArcade;

public class MiniJuegoRetosVista {

    public void mostrarDescripcionReto() {
        System.out.println("=== RETO ACTUAL ===");
        System.out.println("Evita registrar gastos en la categoría 'Comida Rápida' durante esta simulación.");
        System.out.println("El sistema verificará tu historial de gastos...\n");
    }

    public void mostrarRetoExitoso() {
        System.out.println("✅ ¡Felicidades! Demostraste disciplina financiera.");
        System.out.println("No registraste ningún gasto en Comida Rápida.");
    }

    public void mostrarRetoFallido() {
        System.out.println("❌ Reto fallido.");
        System.out.println("Encontramos gastos en 'Comida Rápida'.");
        System.out.println("Consejo: La comida rápida es uno de los mayores 'gastadores silenciosos'.");
    }
}
