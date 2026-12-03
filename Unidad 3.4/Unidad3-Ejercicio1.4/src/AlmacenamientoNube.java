public class AlmacenamientoNube extends AlmacenamientoServidor {

    private double costoPorGbMensual;

    public AlmacenamientoNube(double capacidadGb, double tasaTransferenciaMb,
                              String proveedor, double costoPorGbMensual) {
        super(capacidadGb, tasaTransferenciaMb, proveedor);
        this.costoPorGbMensual = costoPorGbMensual;
    }

    @Override
    public double calcularCosto() {
        return capacidadGb * costoPorGbMensual;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Costo mensual: $" + calcularCosto());
    }
}