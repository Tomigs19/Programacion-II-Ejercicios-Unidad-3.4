public class CuentaCorporativa extends CuentaSocial {

    private int limiteAdministradores;
    private String sitioWeb;

    public CuentaCorporativa(String username, String email, int seguidores,
                             int limiteAdministradores, String sitioWeb) {
        super(username, email, seguidores);
        this.limiteAdministradores = limiteAdministradores;
        this.sitioWeb = sitioWeb;
    }

    @Override
    public double calcularAlcance() {
        return seguidores * 0.9 + limiteAdministradores * 100;
    }

    @Override
    public void mostrarEstado() {
        super.mostrarEstado();
        System.out.println("Límite de administradores: " + limiteAdministradores);
        System.out.println("Sitio web: " + sitioWeb);
    }
}