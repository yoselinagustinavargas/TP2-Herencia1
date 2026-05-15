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

    @Override
    public void coberturaOS() {
        System.out.println("Cobertura pediátrica habilitada");
    }

    @Override
    public void descuento() {
        System.out.println("Descuento del 20%");
    }

    @Override
    public void vademecum() {
        System.out.println("Vademecum pediátrico");
    }

    @Override
    public void tipoDieta() {
        System.out.println("Dieta blanda");
    }

    @Override
    public void mostrarDatos() {
        super.mostrarDatos();

        System.out.println("Peso: " + peso);
        System.out.println("Celular: " + celular);
        System.out.println("Tutor: " + tutor);
    }
}