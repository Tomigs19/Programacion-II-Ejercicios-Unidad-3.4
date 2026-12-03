public class LocalComercial extends Inmueble {

    private boolean vidrieraCalle;
    private String zonificacion;

    public LocalComercial(String direccion, double superficieMetros2,
                          double precioBase, boolean vidrieraCalle,
                          String zonificacion) {
        super(direccion, superficieMetros2, precioBase);
        this.vidrieraCalle = vidrieraCalle;
        this.zonificacion = zonificacion;
    }

    @Override
    public double calcularTasacion() {
        double tasacion = precioBase;

        if (vidrieraCalle) {
            tasacion += precioBase * 0.15;
        }

        if (zonificacion.equalsIgnoreCase("Comercial")) {
            tasacion += precioBase * 0.20;
        }

        return tasacion;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Vidriera a la calle: " + vidrieraCalle);
        System.out.println("Zonificación: " + zonificacion);
    }
}