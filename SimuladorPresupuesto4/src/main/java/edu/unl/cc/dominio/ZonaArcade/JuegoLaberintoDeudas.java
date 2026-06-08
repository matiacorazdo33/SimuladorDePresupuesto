package edu.unl.cc.dominio.ZonaArcade;
import edu.unl.cc.dominio.Usuario;
import edu.unl.cc.vista.ZonaArcade.JuegoLaberintoDeudasVista;

import java.util.Scanner;

public class JuegoLaberintoDeudas {

    public void jugar(Usuario usuario, Scanner teclado) {
        JuegoLaberintoDeudasVista vista = new JuegoLaberintoDeudasVista(teclado);

        vista.mostrarBienvenida();

        if (usuario.getVidasJuegoPrincipal() <= 0) {
            vista.mostrarSinVidas();
            return;
        }

        boolean laberintoSuperado = true;

        for (int habitacion = 1; habitacion <= 12; habitacion++) {

            if (usuario.getVidasJuegoPrincipal() <= 0) {
                laberintoSuperado = false;
                break;
            }

            vista.mostrarEncabezadoHabitacion(habitacion, usuario.getVidasJuegoPrincipal());

            boolean victoriaEnCombate = procesarEnemigoHabitacion(habitacion, vista);

            if (victoriaEnCombate) {
                vista.mostrarVictoriaCombate();
            } else {
                vista.mostrarDerrotaCombate();
                usuario.adicionarVidas(-1);

                if (usuario.getVidasJuegoPrincipal() <= 0) {
                    vista.mostrarGameOver();
                    laberintoSuperado = false;
                    break;
                } else {
                    vista.mostrarVidasRestantes(usuario.getVidasJuegoPrincipal());
                }
            }
        }

        if (laberintoSuperado) {
            vista.mostrarVictoriaFinal();
            usuario.ganarPuntos(600);
        } else {
            vista.mostrarDerrotaFinal();
        }
    }

    private boolean procesarEnemigoHabitacion(int num, JuegoLaberintoDeudasVista vista) {
        String respuesta;

        switch (num) {
            case 1:
                vista.mostrarEnemigo(
                        "¡Aparece el MONSTRUO GASTO HORMIGA! 🐜\nTe ataca con compras hormiga de cafés diarios y suscripciones que no usas.",
                        "Defensa: ¿Qué porcentaje máximo de tus ingresos se sugiere destinar a antojos/deseos?",
                        "El 30% según la regla de presupuesto 50/30/20.",
                        "El 70% para vivir el momento sin remordimientos."
                );
                respuesta = vista.leerRespuesta();
                return respuesta.equals("A");

            case 2:
                vista.mostrarEnemigo(
                        "¡Aparece el DRAGÓN DE LA TARJETA DE CRÉDITO! 🐉\nTe quema con su aliento de 'Monto Mínimo Obligatorio' e intereses compuestos.",
                        "Defensa: Si pagas solo el 'Monto Mínimo' de tu estado de cuenta, ¿qué ocurre?",
                        "Tu deuda se congela temporalmente y no genera penalizaciones.",
                        "Casi todo va a intereses y tu deuda se extenderá por años."
                );
                respuesta = vista.leerRespuesta();
                return respuesta.equals("B");

            case 3:
                vista.mostrarEnemigo(
                        "¡Aparece el GHOUL DEL PRÉSTAMO GOTA A GOTA! 💸\nTe arrastra a callejones oscuros prometiendo dinero rápido sin papeleo.",
                        "Defensa: ¿Cuál es el mayor peligro de acudir a estos prestamistas informales?",
                        "Tasas de interés usureras (ilegales) y métodos de cobro violentos.",
                        "Que te piden demasiados documentos bancarios."
                );
                respuesta = vista.leerRespuesta();
                return respuesta.equals("A");

            case 4:
                vista.mostrarEnemigo(
                        "¡Te embosca el GOBLIN DE LAS COMPRAS POR IMPULSO! 🛍️\nTe lanza hechizos de '¡ÚLTIMAS UNIDADES! ¡COMPRA YA!' en tiendas online.",
                        "Defensa: ¿Qué regla psicológica es ideal para destruir a este goblin?",
                        "La regla de esperar 24 o 48 horas antes de comprar para enfriar la mente.",
                        "Guardar los datos de tu tarjeta en el navegador para agilizar la compra."
                );
                respuesta = vista.leerRespuesta();
                return respuesta.equals("A");

            case 5:
                vista.mostrarEnemigo(
                        "¡Caes en la CIÉNAGA DE LOS GASTOS VAMPIRO! 🧛\nSon gastos fijos ocultos que te desangran mes a mes sin que te des cuenta.",
                        "Defensa: ¿Cuál de estos es un ejemplo clásico de un gasto vampiro?",
                        "Comprar un helado un fin de semana.",
                        "Una fuga de agua en casa o mantener electrodomésticos viejos conectados."
                );
                respuesta = vista.leerRespuesta();
                return respuesta.equals("B");

            case 6:
                vista.mostrarEnemigo(
                        "¡Se levanta la MOMIA DE LA INFLACIÓN LIFESTYLE! 📈\nTe maldice haciendo que gastes más dinero cada vez que consigues un aumento.",
                        "Defensa: ¿Cómo contrarrestas el aumento de tu estilo de vida?",
                        "Aumentando inmediatamente tu porcentaje de ahorro antes de gastar la diferencia.",
                        "Cambiando de auto y de celular cada vez que suban tu sueldo."
                );
                respuesta = vista.leerRespuesta();
                return respuesta.equals("A");

            case 7:
                vista.mostrarEnemigo(
                        "¡Ruge el QUIMERA DE LOS CRÉDITOS DE CONSUMO! 🦁\nTe tienta a financiar viajes, ropa y cenas lujosas a 24 cuotas.",
                        "Defensa: ¿Cuál es una regla de oro sobre el uso de deudas de consumo?",
                        "Son excelentes porque el dinero de hoy vale más que el de mañana.",
                        "Se deben evitar, pues financian bienes que se deprecian o desaparecen rápido."
                );
                respuesta = vista.leerRespuesta();
                return respuesta.equals("B");

            case 8:
                vista.mostrarEnemigo(
                        "¡Te acecha el FANTASMA DE LA FALTA DE FONDO DE EMERGENCIA! 👻\nEspera a que tu auto falle o te enfermes para lanzarte al pozo de las deudas.",
                        "Defensa: ¿De cuánto debería ser un fondo de emergencia óptimo?",
                        "De 3 a 6 meses de tus gastos básicos de subsistencia.",
                        "Lo equivalente a una semana de salario."
                );
                respuesta = vista.leerRespuesta();
                return respuesta.equals("A");

            case 9:
                vista.mostrarEnemigo(
                        "¡Aparece el DEMONIO DEL CO-FIRMANTISMO (SER FIADOR)! 🤝\nTe suplica con ojos de cordero que firmes como garante de la deuda de un amigo.",
                        "Defensa: Si firmas como fiador/garante, legalmente estás aceptando:",
                        "Solo acompañar al titular a pagar las cuotas mensuales.",
                        "Pagar el 100% de la deuda si el titular decide no pagar."
                );
                respuesta = vista.leerRespuesta();
                return respuesta.equals("B");

            case 10:
                vista.mostrarEnemigo(
                        "¡Te ataca el CÉRBERO DE LAS TARIFAS Y COMISIONES OCULTAS! 🐕\nMuerde tus cuentas con seguros no solicitados y comisiones de mantenimiento.",
                        "Defensa: ¿Cómo desarmas las comisiones abusivas de los bancos?",
                        "Revisando tus estados de cuenta mensualmente y reclamando cargos no firmados.",
                        "Dejando de pagar la tarjeta por completo para que no cobren nada."
                );
                respuesta = vista.leerRespuesta();
                return respuesta.equals("A");

            case 11:
                vista.mostrarEnemigo(
                        "¡Te bloquea el paso el TITÁN DEL SOBRE-ENDEUDAMIENTO! 🗿\nIntenta aplastarte cuando tus deudas superan tu capacidad de pago mensual.",
                        "Defensa: ¿Cuál es el límite máximo recomendado de tu salario dedicado a pagar deudas?",
                        "No debe superar el 35% o 40% de tus ingresos netos.",
                        "Puedes endeudarte hasta el 90% si tienes un trabajo estable."
                );
                respuesta = vista.leerRespuesta();
                return respuesta.equals("A");

            case 12:
                vista.mostrarEnemigo(
                        "🎮 ¡EL JEFE FINAL DE LA MAZMORRA: SEÑOR DE LA IGNORANCIA FINANCIERA! 👑\nUn coloso de pura oscuridad que se alimenta de las personas que no leen contratos.",
                        "Defensa: ¿Qué métrica anual (que incluye tasa de interés, comisiones y seguros) debes revisar SIEMPRE antes de firmar cualquier crédito?",
                        "El CAT (Costo Anual Total) o la TCEA (Tasa de Costo Efectivo Anual).",
                        "Solo el monto de la cuota mensual que te diga el asesor."
                );
                respuesta = vista.leerRespuesta();
                return respuesta.equals("A");
        }
        return false;
    }
}