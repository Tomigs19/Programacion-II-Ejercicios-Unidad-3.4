public class PatrullaPolicial extends VehiculoEmergencia {

    private int cantidadEfectivos;
    private boolean blindaje;

    public PatrullaPolicial(String patente, String estacionBase,
                            int cantidadEfectivos, boolean blindaje) {
        super(patente, estacionBase);
        this.cantidadEfectivos = cantidadEfectivos;
        this.blindaje = blindaje;
    }

    @Override
    public void activarAlerta() {
        enServicio = true;
        System.out.println("Patrulla policial despachada. Balizas activadas.");
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Efectivos: " + cantidadEfectivos);
        System.out.println("Blindaje: " + blindaje);
    }
}