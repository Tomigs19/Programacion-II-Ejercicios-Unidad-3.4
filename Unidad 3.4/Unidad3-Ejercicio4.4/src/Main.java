public class Main {
    public static void main(String[] args) {

        ProfesorTitular profesor =
                new ProfesorTitular("Carlos", "P001", 10, 20, "Titular");

        Investigador investigador =
                new Investigador("Laura", "I001", 5, 12, 100000);

        AyudanteCatedra ayudante =
                new AyudanteCatedra("Pedro", "A001", 2, 8);

        System.out.println("PROFESOR TITULAR");
        profesor.mostrarInformacion();

        System.out.println("\nINVESTIGADOR");
        investigador.mostrarInformacion();

        System.out.println("\nAYUDANTE DE CÁTEDRA");
        ayudante.mostrarInformacion();
    }
}