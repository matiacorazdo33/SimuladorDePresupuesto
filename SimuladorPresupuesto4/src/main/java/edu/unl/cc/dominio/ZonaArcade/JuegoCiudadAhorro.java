package edu.unl.cc.dominio.ZonaArcade;
import edu.unl.cc.dominio.Usuario;
import edu.unl.cc.vista.ZonaArcade.JuegoCiudadAhorroVista;

import java.util.Scanner;

public class JuegoCiudadAhorro {

    public void jugar(Usuario usuario, Scanner teclado) {
        JuegoCiudadAhorroVista vista = new JuegoCiudadAhorroVista(teclado);

        vista.mostrarBienvenida();

        if (usuario.getVidasJuegoPrincipal() <= 0) {
            vista.mostrarSinVidas();
            return;
        }

        double fondosCiudad = 3000.0;
        double bonoTienda = usuario.getBonoCiudadAhorro();
        fondosCiudad += bonoTienda;
        usuario.incrementarBonoCiudadAhorro(-bonoTienda);

        if (bonoTienda > 0) {
            vista.mostrarBonoAplicado(bonoTienda);
        }

        boolean ciudadViva = true;

        for (int mes = 1; mes <= 12 && ciudadViva; mes++) {
            vista.mostrarEncabezadoMes(mes, fondosCiudad);

            fondosCiudad = procesarEventoMes(mes, fondosCiudad, vista);

            if (mes % 3 == 0) {
                fondosCiudad += 2000.0;
                vista.mostrarRecaudacionTrimestral();
            }

            vista.mostrarReporteMes(mes, fondosCiudad);

            if (fondosCiudad <= 0) {
                ciudadViva = false;
            }
        }

        if (ciudadViva) {
            vista.mostrarVictoria(fondosCiudad);
            usuario.ganarPuntos(500);
        } else {
            usuario.adicionarVidas(-1);
            vista.mostrarDerrota(usuario.getVidasJuegoPrincipal());
        }
    }

    private double procesarEventoMes(int mes, double fondos, JuegoCiudadAhorroVista vista) {
        int seleccion;

        switch (mes) {
            case 1:
                vista.mostrarOpcionesEvento(
                        "[MES 1]: Un fuerte temporal invernal daña las avenidas principales.",
                        "Reparación exprés premium inmediata (Costo: $1000)",
                        "Reparación económica con bacheo superficial (Costo: $300)"
                );
                seleccion = vista.leerSeleccion();
                fondos -= (seleccion == 1) ? 1000 : 300;
                break;
            case 2:
                vista.mostrarOpcionesEvento(
                        "[MES 2]: El sindicato de transporte público exige subsidios para el combustible.",
                        "Ceder y pagar el subsidio para evitar paros (Costo: $800)",
                        "Negar subsidio y autorizar aumento de tarifa al ciudadano (Costo: $0)"
                );
                seleccion = vista.leerSeleccion();
                fondos -= (seleccion == 1) ? 800 : 0;
                break;
            case 3:
                vista.mostrarOpcionesEvento(
                        "[MES 3]: Campaña de modernización ecológica: instalar paneles solares.",
                        "Invertir en energía renovable para ahorrar a largo plazo (Costo: $1200)",
                        "Seguir usando la red eléctrica tradicional costosa (Costo: $0)"
                );
                seleccion = vista.leerSeleccion();
                fondos -= (seleccion == 1) ? 1200 : 0;
                break;
            case 4:
                vista.mostrarOpcionesEvento(
                        "[MES 4]: Los hospitales públicos necesitan insumos médicos de urgencia.",
                        "Comprar equipamiento de alta calidad (Costo: $1500)",
                        "Adquirir un lote básico de emergencia (Costo: $500)"
                );
                seleccion = vista.leerSeleccion();
                fondos -= (seleccion == 1) ? 1500 : 500;
                break;
            case 5:
                vista.mostrarOpcionesEvento(
                        "[MES 5]: Oportunidad turística: Organizar las fiestas patronales de la ciudad.",
                        "Invertir en publicidad y grandes conciertos para atraer comercio (Costo: $1000)",
                        "Hacer un evento austero y cultural pequeño (Costo: $200)"
                );
                seleccion = vista.leerSeleccion();
                fondos -= (seleccion == 1) ? 1000 : 200;
                break;
            case 6:
                vista.mostrarOpcionesEvento(
                        "[MES 6]: El departamento de agua potable reporta una fuga masiva en las tuberías matrices.",
                        "Cambiar toda la tubería antigua por materiales nuevos (Costo: $1400)",
                        "Poner parches metálicos temporales (Costo: $400)"
                );
                seleccion = vista.leerSeleccion();
                fondos -= (seleccion == 1) ? 1400 : 400;
                break;
            case 7:
                vista.mostrarOpcionesEvento(
                        "[MES 7]: Un grupo de inversores privados quiere abrir un centro comercial en terrenos públicos.",
                        "Cobrarles una tasa preferencial baja para generar empleo futuro (Ganas: $300)",
                        "Venderles el derecho de suelo a precio de mercado completo (Ganas: $1200)"
                );
                seleccion = vista.leerSeleccion();
                fondos += (seleccion == 1) ? 300 : 1200;
                break;
            case 8:
                vista.mostrarOpcionesEvento(
                        "[MES 8]: Ola de delincuencia en el sector comercial. Los ciudadanos piden seguridad.",
                        "Contratar más patrullas y cámaras de vigilancia inteligentes (Costo: $1100)",
                        "Redistribuir los policías actuales sin gastar dinero (Costo: $0)"
                );
                seleccion = vista.leerSeleccion();
                fondos -= (seleccion == 1) ? 1100 : 0;
                break;
            case 9:
                vista.mostrarOpcionesEvento(
                        "[MES 9]: Las escuelas municipales necesitan mantenimiento antes del inicio de clases.",
                        "Pintura, techado y laboratorios de computación nuevos (Costo: $1300)",
                        "Solo reparar los techos dañados (Costo: $400)"
                );
                seleccion = vista.leerSeleccion();
                fondos -= (seleccion == 1) ? 1300 : 400;
                break;
            case 10:
                vista.mostrarOpcionesEvento(
                        "[MES 10]: Se descubre un error de recaudación y hay un excedente de impuestos no cobrados.",
                        "Amnistía fiscal: cobrar solo una parte para aliviar a la gente (Ganas: $500)",
                        "Ejecutar cobros coactivos estrictos para recaudar todo (Ganas: $1500)"
                );
                seleccion = vista.leerSeleccion();
                fondos += (seleccion == 1) ? 500 : 1500;
                break;
            case 11:
                vista.mostrarOpcionesEvento(
                        "[MES 11]: El cuerpo de bomberos solicita la renovación de sus camiones antiguos.",
                        "Comprar un camión cisterna moderno (Costo: $1600)",
                        "Darle mantenimiento mecánico al camión viejo (Costo: $300)"
                );
                seleccion = vista.leerSeleccion();
                fondos -= (seleccion == 1) ? 1600 : 300;
                break;
            case 12:
                vista.mostrarOpcionesEvento(
                        "[MES 12]: Temporada navideña. Los empleados municipales exigen su bono de fin de año.",
                        "Pagar el bono navideño completo (Costo: $1000)",
                        "Postergar el bono para el próximo año fiscal (Costo: $0)"
                );
                seleccion = vista.leerSeleccion();
                fondos -= (seleccion == 1) ? 1000 : 0;
                break;
        }
        return fondos;
    }
}