public class Main {
    public static void main(String[] args) {

        SillaErgonomica silla =
                new SillaErgonomica("Metal", "Negro", 12, true, true);

        EscritorioModular escritorio =
                new EscritorioModular("Madera", "Marrón", 35, 2.5, 3);

        ArchivoRodante archivo =
                new ArchivoRodante("Metal", "Gris", 50, 5, true);

        System.out.println("SILLA");
        silla.mostrarInformacion();

        System.out.println("\nESCRITORIO");
        escritorio.mostrarInformacion();

        System.out.println("\nARCHIVO");
        archivo.mostrarInformacion();
    }
}