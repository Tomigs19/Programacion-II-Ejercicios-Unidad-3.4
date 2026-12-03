public class UnidadNAS extends AlmacenamientoServidor {

    private int cantidadBahias;

    public UnidadNAS(double capacidadGb, double tasaTransferenciaMb,
                     String proveedor, int cantidadBahias) {
        super(capacidadGb, tasaTransferenciaMb, proveedor);
        this.cantidadBahias = cantidadBahias;
    }

    @Override
    public double calcularCosto() {
        return capacidadGb * 10 + cantidadBahias * 5000;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Bahías: " + cantidadBahias);
        System.out.println("Costo: $" + calcularCosto());
    }
}