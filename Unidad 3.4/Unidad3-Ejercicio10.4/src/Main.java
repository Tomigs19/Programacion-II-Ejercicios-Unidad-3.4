public class Main {
    public static void main(String[] args) {

        Casa casa = new Casa(
                "San Martín 100", 150, 80000000, 100, 2);

        Departamento departamento = new Departamento(
                "Mendoza 500", 80, 60000000, 50000, 5);

        LocalComercial local = new LocalComercial(
                "Peatonal 200", 100, 90000000, true, "Comercial");

        System.out.println("CASA");
        casa.mostrarInformacion();

        System.out.println("\nDEPARTAMENTO");
        departamento.mostrarInformacion();

        System.out.println("\nLOCAL COMERCIAL");
        local.mostrarInformacion();
    }
}