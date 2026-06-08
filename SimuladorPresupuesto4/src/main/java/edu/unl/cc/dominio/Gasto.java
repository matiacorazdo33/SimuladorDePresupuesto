package edu.unl.cc.dominio;

import edu.unl.cc.dominio.Transaccion;

public class Gasto extends Transaccion {

    private String prioridad;

    public Gasto(double monto, String fecha, String categoria, String prioridad) {
        super(monto, fecha, categoria);
        this.prioridad = validarPrioridad(prioridad);
    }

    public double calcularGasto() {
        return super.getMonto();
    }

    private String validarPrioridad(String prioridad) {
        if (prioridad == null || prioridad.trim().isEmpty()) {
            return "Media"; // Valor por defecto seguro en caso de error
        }
        return prioridad;
    }

    public String getPrioridad() {
        return this.prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = validarPrioridad(prioridad);
    }
}