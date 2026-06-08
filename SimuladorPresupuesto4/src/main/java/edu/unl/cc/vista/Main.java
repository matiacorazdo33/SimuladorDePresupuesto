package edu.unl.cc.vista;

import edu.unl.cc.dominio.ControladorFinanciero;
import edu.unl.cc.vista.ControladorFinancieroVista;

public class Main {

    public static void main(String[] args) {
        ControladorFinanciero controlador = new ControladorFinanciero();
        controlador.iniciarEcosistema();
    }
}