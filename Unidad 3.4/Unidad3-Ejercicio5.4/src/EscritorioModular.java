public class EscritorioModular extends Mueble {

    private double superficie;
    private int cantidadCajoneras;

    public EscritorioModular(String material, String color, double pesoKg,
                             double superficie, int cantidadCajoneras) {
        super(material, color, pesoKg);
        this.superficie = superficie;
        this.cantidadCajoneras = cantidadCajoneras;
    }

    @Override
    public double calcularEnvio() {
        return super.calcularEnvio() + 5000;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Superficie: " + superficie + " m2");
        System.out.println("Cajoneras: " + cantidadCajoneras);
    }
}