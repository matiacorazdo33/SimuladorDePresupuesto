package edu.unl.cc.dominio;
import edu.unl.cc.dominio.Transaccion;

public class Ingreso extends Transaccion {

    private String fuente;

    public Ingreso(double monto, String fecha, String categoria, String fuente) {
        super(monto, fecha, categoria);
        this.fuente = validarFuente(fuente);
    }

    public double calcularIngreso() {
        return super.getMonto();
    }

    private String validarFuente(String fuente) {
        if (fuente == null || fuente.trim().isEmpty()) {
            return "Fuente No Especificada"; // Valor por defecto seguro
        }
        return fuente;
    }

    public String getFuente() {
        return this.fuente;
    }

    public void setFuente(String fuente) {
        this.fuente = validarFuente(fuente);
    }
}