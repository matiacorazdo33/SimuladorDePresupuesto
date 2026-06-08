package edu.unl.cc.dominio;

public abstract class Transaccion {

    private double monto;
    private String fecha;
    private String categoria;

    protected Transaccion(double monto, String fecha, String categoria) {
        setMonto(monto); // Reutiliza la validación defensiva del setter
        this.fecha = validarCadena(fecha, "Fecha No Definida");
        this.categoria = validarCadena(categoria, "General");
    }

    public void mostrarDetalle() {
        System.out.printf("[%s] Categoría: %s | Monto: $%.2f%n",
                this.fecha, this.categoria, this.monto);
    }


    private String validarCadena(String texto, String valorPorDefecto) {
        if (texto == null || texto.trim().isEmpty()) {
            return valorPorDefecto;
        }
        return texto;
    }

    public double getMonto() {
        return this.monto;
    }

    public void setMonto(double monto) {
        if (monto < 0) {
            this.monto = 0.0;
        } else {
            this.monto = monto;
        }
    }

    public String getFecha() {
        return this.fecha;
    }

    public void setFecha(String fecha) {this.fecha = validarCadena(fecha, "Fecha No Definida");}

    public String getCategoria() {
        return this.categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = validarCadena(categoria, "General");
    }
}