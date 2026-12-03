public class ArchivoRodante extends Mueble {

    private int cantidadGavetas;
    private boolean sistemaSeguridad;

    public ArchivoRodante(String material, String color, double pesoKg,
                          int cantidadGavetas, boolean sistemaSeguridad) {
        super(material, color, pesoKg);
        this.cantidadGavetas = cantidadGavetas;
        this.sistemaSeguridad = sistemaSeguridad;
    }

    @Override
    public double calcularEnvio() {
        return super.calcularEnvio() + 7000;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Gavetas: " + cantidadGavetas);
        System.out.println("Sistema de seguridad: " + sistemaSeguridad);
    }
}