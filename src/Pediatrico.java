package src;
import src.Interfaces.Administracion;
import src.Interfaces.Nutricion;

public class Pediatrico extends Paciente 
implements Administracion, Nutricion {

    private double peso;
    private String celular;
    private String tutor;

    public Pediatrico(String dni, String nombre, String obraSocial,
                      double peso, String celular, String tutor) {

        super(dni, nombre, obraSocial);

        this.peso = peso;
        this.celular = celular;
        this.tutor = tutor;
    }

    public void coberturaOS() {
        System.out.println("Cobertura pediátrica habilitada");
    }

    public void descuento() {
        System.out.println("Descuento del 20%");
    }

    public void vademecum() {
        System.out.println("Vademecum pediátrico");
    }

    public void tipoDieta() {
        System.out.println("Dieta blanda");
    }

    public void alimentosRecomendados() {
        System.out.println("Alimentos recomendados para el paciente");
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();

        System.out.println("Peso: " + peso);
        System.out.println("Celular: " + celular);
        System.out.println("Tutor: " + tutor);
    }
}