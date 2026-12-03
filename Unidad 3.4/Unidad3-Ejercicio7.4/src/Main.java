public class Main {
    public static void main(String[] args) {

        Lavarropa lavarropa =
                new Lavarropa("Samsung", 600000, 2, 8, 12);

        Heladera heladera =
                new Heladera("Whirlpool", 900000, 3, 100, true);

        System.out.println("LAVARROPA");
        lavarropa.mostrarInformacion();

        System.out.println("\nHELADERA");
        heladera.mostrarInformacion();
    }
}