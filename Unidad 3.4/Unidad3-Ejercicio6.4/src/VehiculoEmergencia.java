public class VehiculoEmergencia {

    protected String patente;
    protected String estacionBase;
    protected boolean enServicio;

    public VehiculoEmergencia(String patente, String estacionBase) {
        this.patente = patente;
        this.estacionBase = estacionBase;
        this.enServicio = false;
    }

    public void activarAlerta() {
        enServicio = true;
        System.out.println("Sirenas y balizas activadas.");
    }

    public void mostrarInformacion() {
        System.out.println("Patente: " + patente);
        System.out.println("Estación base: " + estacionBase);
        System.out.println("En servicio: " + enServicio);
    }
}