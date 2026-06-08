package edu.unl.cc.dominio;
import edu.unl.cc.dominio.Ingreso;
import edu.unl.cc.dominio.Gasto;

public class Usuario {
    private String nombre;
    private String correo;
    private String contrasena;
    private double saldoDisponible;
    private int puntosExperiencia;
    private Presupuesto presupuesto;

    private int vidasJuegoPrincipal = 3;

    public Usuario(String nombre, String correo, String contrasena, double limitePresupuesto, double saldoInicial) {
        this.nombre = nombre;
        this.correo = correo;
        this.contrasena = contrasena;
        this.saldoDisponible = saldoInicial;
        this.puntosExperiencia = 0;
        this.presupuesto = new Presupuesto(limitePresupuesto);
    }

    public int getVidasJuegoPrincipal() {
        return this.vidasJuegoPrincipal;
    }

    public void adicionarVidas(int cantidad) {
        this.vidasJuegoPrincipal += cantidad;
        // Evitamos que las vidas bajen de cero
        if (this.vidasJuegoPrincipal < 0) {
            this.vidasJuegoPrincipal = 0;
        }
    }
    private double bonoCiudadAhorro = 0.0;

    public boolean IniciarSesion(String identificador, String pass) {
        return (identificador.equals(this.nombre) || identificador.equals(this.correo)) && pass.equals(this.contrasena);
    }

    public void RegistrarIngreso(double m, String f, String cat, String fu) {
        this.saldoDisponible += m;
        Ingreso nuevoIngreso = new Ingreso(m, f, cat, fu);
        this.presupuesto.agregarTransaccion(nuevoIngreso);
    }

    public void RegistrarGasto(double m, String f, String cat, String prio) {
        this.saldoDisponible -= m;
        Gasto nuevoGasto = new Gasto(m, f, cat, prio);
        this.presupuesto.agregarTransaccion(nuevoGasto);
    }

    public void ganarPuntos(int puntos) {this.puntosExperiencia += puntos;}

    public double verSaldo() {
        return this.saldoDisponible;
    }

    public int getPuntosExperiencia() {
        return this.puntosExperiencia;
    }

    public Presupuesto getPresupuesto() {
        return this.presupuesto;
    }

    public String getNombre() {
        return this.nombre;
    }

    public double getBonoCiudadAhorro() {
        return this.bonoCiudadAhorro;
    }

    public void incrementarBonoCiudadAhorro(double cantidad) {
        this.bonoCiudadAhorro += cantidad;
    }
}