package src;

import src.Interfaces.Administracion;
import src.Interfaces.ClinicaMedica;

public class Adulto extends Paciente
implements Administracion, ClinicaMedica {

    private String pa;
    private double altura;
    private double peso;

    public Adulto(String dni, String nombre, String obraSocial,
                   String pa, double altura, double peso) {

        super(dni, nombre, obraSocial);

        this.pa = pa;
        this.altura = altura;
        this.peso = peso;
    }
    
    public void coberturaOS() {
        System.out.println("Cobertura adultos");
    }

    
    public void descuento() {
        System.out.println("Descuento del 10%");
    }

    public void vademecum() {
        System.out.println("Vademecum adultos");
    }


    public void recetaRx() {
        System.out.println("Receta Rx realizada");
    }

    
    public void analisisSangre() {
        System.out.println("Análisis de sangre solicitado");    }
    
    public void mostrarDatos() {
        super.mostrarDatos();

        System.out.println("P.A: " + pa);
        System.out.println("Altura: " + altura);
        System.out.println("Peso: " + peso);
    }
}
