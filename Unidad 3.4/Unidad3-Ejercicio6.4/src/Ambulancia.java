public class Ambulancia extends VehiculoEmergencia {

    private double stockOxigeno;
    private int medicosAbordo;

    public Ambulancia(String patente, String estacionBase,
                      double stockOxigeno, int medicosAbordo) {
        super(patente, estacionBase);
        this.stockOxigeno = stockOxigeno;
        this.medicosAbordo = medicosAbordo;
    }

    @Override
    public void activarAlerta() {
        enServicio = true;
        System.out.println("Ambulancia despachada. Sirena sanitaria activada.");
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Oxígeno: " + stockOxigeno + " litros");
        System.out.println("Médicos a bordo: " + medicosAbordo);
    }
}