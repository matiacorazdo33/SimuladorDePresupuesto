package edu.unl.cc.dominio.ZonaArcade;

public abstract class Juego {
    private String nombre;

    public Juego(String nombre) {
        this.nombre = nombre;
    }

    public void iniciarJuego() {
        System.out.println("\n--- " + nombre.toUpperCase() + " ---");
        System.out.println("Cargando interfaz del juego... ¡Mucha suerte!");
    }

    public void mostrarResultados(boolean gano, String recompensa) {
        System.out.println("\n=== RESULTADOS DE LA PARTIDA ===");
        if (gano) {
            System.out.println("¡Felicidades! Has superado el desafío con éxito.");
            System.out.println("Premio: " + recompensa);
        } else {
            System.out.println("No has alcanzado el objetivo esta vez. ¡Sigue entrenando tus finanzas!");
        }
    }

    public String getNombre() {
        return nombre;
    }
}