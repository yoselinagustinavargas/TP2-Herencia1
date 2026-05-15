package src;

import src.Interfaces.Administracion;
import src.Interfaces.ClinicaMedica;
import src.Interfaces.Nutricion;

public class Internado extends Paciente
implements Administracion, Nutricion, ClinicaMedica {

    private String habitacion;
    private String pa;
    private String rh;

    public Internado(String dni, String nombre, String obraSocial,
                     String habitacion, String pa, String rh) {
        super(dni, nombre, obraSocial);
        this.habitacion = habitacion;
        this.pa = pa;
        this.rh = rh;
    }

    public void coberturaOS() {
        System.out.println("Cobertura internado");
    }
    public void descuento() {
        System.out.println("Descuento del 10%");
    }
    public void vademecum() {
        System.out.println("Vademecum internado");
    }

    public void tipoDieta() {
        System.out.println("Dieta hospitalaria según internación");
    }

    public void alimentosRecomendados() {
        System.out.println("Alimentos según plan nutricional de internado");
    }

    public void recetaRx() {
        System.out.println("Receta Rx realizada (internado)");
    }

    public void analisisSangre() {
        System.out.println("Análisis de sangre solicitado (internado)");
    }

    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Habitación: " + habitacion);
        System.out.println("P.A: " + pa);
        System.out.println("RH: " + rh);
    }
    
}