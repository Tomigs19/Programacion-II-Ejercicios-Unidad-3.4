public class Casa extends Inmueble {

    private double superficiePatio;
    private int cantidadPlantas;

    public Casa(String direccion, double superficieMetros2, double precioBase,
                double superficiePatio, int cantidadPlantas) {
        super(direccion, superficieMetros2, precioBase);
        this.superficiePatio = superficiePatio;
        this.cantidadPlantas = cantidadPlantas;
    }

    @Override
    public double calcularTasacion() {
        return precioBase + superficiePatio * 50000 + cantidadPlantas * 1000000;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Superficie del patio: " + superficiePatio + " m2");
        System.out.println("Plantas: " + cantidadPlantas);
    }
}