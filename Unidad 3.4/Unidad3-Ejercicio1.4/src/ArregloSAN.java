public class ArregloSAN extends AlmacenamientoServidor {

    private int cantidadDiscos;

    public ArregloSAN(double capacidadGb, double tasaTransferenciaMb,
                      String proveedor, int cantidadDiscos) {
        super(capacidadGb, tasaTransferenciaMb, proveedor);
        this.cantidadDiscos = cantidadDiscos;
    }

    @Override
    public double calcularRendimiento() {
        return tasaTransferenciaMb * 1.5;
    }

    @Override
    public double calcularCosto() {
        return capacidadGb * 15 + cantidadDiscos * 10000;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Discos: " + cantidadDiscos);
        System.out.println("Rendimiento: " + calcularRendimiento() + " MB/s");
        System.out.println("Costo: $" + calcularCosto());
    }
}