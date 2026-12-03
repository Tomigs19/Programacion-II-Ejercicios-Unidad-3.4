public class Main {
    public static void main(String[] args) {

        UnidadNAS nas = new UnidadNAS(4000, 150, "Synology", 4);
        ArregloSAN san = new ArregloSAN(10000, 500, "Dell", 8);
        AlmacenamientoNube nube =
                new AlmacenamientoNube(2000, 300, "AWS", 2);

        System.out.println("UNIDAD NAS");
        nas.mostrarInformacion();

        System.out.println("\nARREGLO SAN");
        san.mostrarInformacion();

        System.out.println("\nALMACENAMIENTO EN NUBE");
        nube.mostrarInformacion();
    }
}