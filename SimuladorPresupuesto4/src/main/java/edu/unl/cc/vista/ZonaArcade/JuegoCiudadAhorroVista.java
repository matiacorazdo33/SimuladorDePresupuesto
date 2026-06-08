package edu.unl.cc.vista.ZonaArcade;
import java.util.Scanner;

public class JuegoCiudadAhorroVista {

    private Scanner teclado;

    public JuegoCiudadAhorroVista(Scanner teclado) {
        this.teclado = teclado;
    }

    public void mostrarBienvenida() {
        System.out.println("\n=======================================================");
        System.out.println("🏙️  SIM CITY FINANCIERO: LA CIUDAD DEL AHORRO (12 MESES) 🏙️");
        System.out.println("=======================================================");
        System.out.println("¡Alcalde! Tu misión es administrar los fondos públicos mes a mes.");
    }

    public void mostrarSinVidas() {
        System.out.println("\n❌ No tienes vidas. Canjea tus XP en la Tienda Arcade.");
    }

    public void mostrarBonoAplicado(double bono) {
        System.out.println("🎁 ¡Bono de la tienda aplicado! +$" + bono + " inyectados a las arcas.");
    }

    public void mostrarEncabezadoMes(int mes, double fondos) {
        System.out.println("\n-------------------------------------------------------");
        System.out.println("📅 [MES " + mes + " / 12] - Estado de fondos actuales: $" + fondos);
        System.out.println("-------------------------------------------------------");
        System.out.println("Decisión gubernamental obligatoria:");
    }

    public void mostrarRecaudacionTrimestral() {
        System.out.println("\n💰 [RECAUDACIÓN TRIMESTRAL] ¡Asignación de fondos! Se han inyectado $2000.0 a las arcas de la ciudad.");
    }

    public void mostrarReporteMes(int mes, double fondos) {
        System.out.println("\n📊 --- REPORTE DE GESTIÓN: FIN DEL MES " + mes + " ---");
        if (fondos > 4000) {
            System.out.println("🟢 ¡Excelente gestión! La ciudad está en superávit y la economía prospera.");
        } else if (fondos >= 1500) {
            System.out.println("🟡 Estado Estable: Fondos en balance neutro. Cuidado con los imprevistos.");
        } else if (fondos > 0) {
            System.out.println("🟠 ALERTA: Fondos críticos. Riesgo alto de parálisis institucional.");
        } else {
            System.out.println("🔴 ¡BANCARROTA! La ciudad se ha quedado sin fondos para operar.");
        }
    }

    public void mostrarVictoria(double fondosFinales) {
        System.out.println("\n=======================================================");
        System.out.println("🏆 ¡FELICIDADES ALCALDE! Superaste los 12 meses de gestión con éxito.");
        System.out.println("Las arcas finales de la ciudad cierran con: $" + fondosFinales);
        System.out.println("🎁 ¡Has ganado 500 XP de recompensa global!");
        System.out.println("=======================================================");
    }

    public void mostrarDerrota(int vidasRestantes) {
        System.out.println("\n=======================================================");
        System.out.println("💀 GAME OVER: Tu administración llevó la ciudad al colapso financiero.");
        System.out.println("❤️ Vidas restantes: x" + vidasRestantes);
        System.out.println("=======================================================");
    }

    public void mostrarOpcionesEvento(String descripcion, String opcion1, String opcion2) {
        System.out.println(descripcion);
        System.out.println("1. " + opcion1);
        System.out.println("2. " + opcion2);
        System.out.print("Selección: ");
    }

    public int leerSeleccion() {
        return teclado.nextInt();
    }
}
