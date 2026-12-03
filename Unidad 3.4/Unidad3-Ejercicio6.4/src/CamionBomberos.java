public class CamionBomberos extends VehiculoEmergencia {

    private double capacidadAgua;
    private double longitudEscala;

    public CamionBomberos(String patente, String estacionBase,
                          double capacidadAgua, double longitudEscala) {
        super(patente, estacionBase);
        this.capacidadAgua = capacidadAgua;
        this.longitudEscala = longitudEscala;
    }

    @Override
    public void activarAlerta() {
        enServicio = true;
        System.out.println("Camión de bomberos despachado. Sirena de incendio activada.");
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Capacidad de agua: " + capacidadAgua + " litros");
        System.out.println("Longitud de escala: " + longitudEscala + " metros");
    }
}