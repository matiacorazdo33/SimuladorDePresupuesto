package edu.unl.cc.dominio;
import edu.unl.cc.dominio.Gasto;
import edu.unl.cc.dominio.Transaccion;
import java.util.ArrayList;
import java.util.List;

public class Presupuesto {

    private double limiteMensual;
    private double gastoActual;
    private List<Transaccion> transacciones;

    public Presupuesto(double limiteMensual) {
        setLimiteMensual(limiteMensual); // Reutiliza validación del setter
        this.gastoActual = 0.0;
        this.transacciones = new ArrayList<>();
    }

    public void actualizarGastoActual() {
        double acumulado = 0.0;
        for (Transaccion transaccion : this.transacciones) {
            if (transaccion instanceof Gasto) {
                acumulado += ((Gasto) transaccion).calcularGasto();
            }
        }
        this.gastoActual = acumulado;
    }

    public double calcularRestante() {
        actualizarGastoActual();
        return this.limiteMensual - this.gastoActual;
    }

    public boolean verificarLimite() {
        actualizarGastoActual();
        return this.gastoActual > this.limiteMensual;
    }


    public void agregarTransaccion(Transaccion transaccion) {
        if (transaccion != null) {
            this.transacciones.add(transaccion);
            actualizarGastoActual();
        }
    }

    public double getLimiteMensual() {
        return this.limiteMensual;
    }

    public void setLimiteMensual(double limiteMensual) {
        if (limiteMensual < 0) {
            this.limiteMensual = 0.0;
        } else {
            this.limiteMensual = limiteMensual;
        }
    }

    public double getGastoActual() {
        actualizarGastoActual();
        return this.gastoActual;
    }

    public ArrayList<Transaccion> getTransacciones() {
        return (ArrayList<Transaccion>) this.transacciones;
    }

    public void setTransacciones(ArrayList<Transaccion> transacciones) {
        if (transacciones != null) {
            this.transacciones = transacciones;
            actualizarGastoActual();
        }
    }
}