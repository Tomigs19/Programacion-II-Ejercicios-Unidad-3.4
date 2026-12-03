public class CuentaCreador extends CuentaSocial {

    private double ingresosPublicidad;
    private int visualizaciones;

    public CuentaCreador(String username, String email, int seguidores,
                         double ingresosPublicidad, int visualizaciones) {
        super(username, email, seguidores);
        this.ingresosPublicidad = ingresosPublicidad;
        this.visualizaciones = visualizaciones;
    }

    @Override
    public double calcularAlcance() {
        return seguidores * 0.7 + visualizaciones * 0.3;
    }

    @Override
    public void mostrarEstado() {
        super.mostrarEstado();
        System.out.println("Ingresos por publicidad: $" + ingresosPublicidad);
        System.out.println("Visualizaciones: " + visualizaciones);
    }
}