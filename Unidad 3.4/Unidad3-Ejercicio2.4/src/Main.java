public class Main {
    public static void main(String[] args) {

        CuentaCreador creador =
                new CuentaCreador("creador123", "creador@gmail.com",
                        10000, 50000, 80000);

        CuentaCorporativa empresa =
                new CuentaCorporativa("empresa", "contacto@empresa.com",
                        20000, 5, "www.empresa.com");

        creador.publicarContenido("Nuevo video");
        empresa.publicarContenido("Nuevo producto");

        System.out.println("\nCUENTA CREADOR");
        creador.mostrarEstado();

        System.out.println("\nCUENTA CORPORATIVA");
        empresa.mostrarEstado();
    }
}