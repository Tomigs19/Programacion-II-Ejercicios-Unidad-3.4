public class CuentaSocial {

    protected String username;
    protected String email;
    protected int seguidores;

    public CuentaSocial(String username, String email, int seguidores) {
        this.username = username;
        this.email = email;
        this.seguidores = seguidores;
    }

    public void publicarContenido(String contenido) {
        System.out.println(username + " publicó: " + contenido);
    }

    public void seguirUsuario() {
        seguidores++;
    }

    public double calcularAlcance() {
        return seguidores * 0.5;
    }

    public void mostrarEstado() {
        System.out.println("Usuario: " + username);
        System.out.println("Seguidores: " + seguidores);
        System.out.println("Alcance: " + calcularAlcance());
    }
}