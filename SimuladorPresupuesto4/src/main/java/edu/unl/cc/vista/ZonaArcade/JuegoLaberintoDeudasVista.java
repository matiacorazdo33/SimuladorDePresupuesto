package edu.unl.cc.vista.ZonaArcade;
import java.util.Scanner;

public class JuegoLaberintoDeudasVista {

    private Scanner teclado;

    public JuegoLaberintoDeudasVista(Scanner teclado) {
        this.teclado = teclado;
    }

    public void mostrarBienvenida() {
        System.out.println("\n=======================================================");
        System.out.println("⚔️  JUEGO: EL LABERINTO DE LAS DEUDAS (12 HABITACIONES) ⚔️");
        System.out.println("=======================================================");
        System.out.println("Avanza por las habitaciones oscuras y derrota a los demonios financieros.");
    }

    public void mostrarSinVidas() {
        System.out.println("\n❌ No tienes vidas. Canjea tus XP en la Tienda Arcade.");
    }

    public void mostrarEncabezadoHabitacion(int habitacion, int vidas) {
        System.out.println("\n-------------------------------------------------------");
        System.out.println("🚪 [HABITACIÓN " + habitacion + " / 12] - Vidas actuales: ❤️ x" + vidas);
        System.out.println("-------------------------------------------------------");
    }

    public void mostrarVictoriaCombate() {
        System.out.println("⚔️ ¡Golpe Crítico! Derrotaste la amenaza usando educación financiera.");
    }

    public void mostrarDerrotaCombate() {
        System.out.println("💥 ¡Auch! El monstruo muerde tus finanzas personales. Pierdes 1 Vida.");
    }

    public void mostrarGameOver() {
        System.out.println("💀 GAME OVER. Caíste en las profundidades de la bancarrota eterna.");
    }

    public void mostrarVidasRestantes(int vidas) {
        System.out.println("❤️ Vidas restantes: x" + vidas);
    }

    public void mostrarVictoriaFinal() {
        System.out.println("\n=======================================================");
        System.out.println("🏆 ¡URRA! Has purificado las 12 habitaciones del Laberinto.");
        System.out.println("Escapaste con éxito de las trampas del endeudamiento sistémico.");
        System.out.println("🎁 Recompensa legendaria del RPG: ¡Ganaste 600 Puntos XP!");
        System.out.println("=======================================================");
    }

    public void mostrarDerrotaFinal() {
        System.out.println("\n=======================================================");
        System.out.println("💀 El laberinto ha reclamado tu alma financiera. Revisa tu estrategia.");
        System.out.println("=======================================================");
    }

    public void mostrarEnemigo(String descripcionEnemigo, String pregunta, String opcionA, String opcionB) {
        System.out.println(descripcionEnemigo);
        System.out.println(pregunta);
        System.out.println("A. " + opcionA);
        System.out.println("B. " + opcionB);
        System.out.print("Elige tu ataque (A/B): ");
    }

    public String leerRespuesta() {
        return teclado.next().toUpperCase();
    }
}