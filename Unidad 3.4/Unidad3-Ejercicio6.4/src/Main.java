public class Main {
    public static void main(String[] args) {

        Ambulancia ambulancia =
                new Ambulancia("AAA111", "Hospital Central", 100, 2);

        CamionBomberos bomberos =
                new CamionBomberos("BBB222", "Cuartel 1", 5000, 25);

        PatrullaPolicial patrulla =
                new PatrullaPolicial("CCC333", "Comisaría 5", 3, true);

        ambulancia.activarAlerta();
        ambulancia.mostrarInformacion();

        System.out.println();

        bomberos.activarAlerta();
        bomberos.mostrarInformacion();

        System.out.println();

        patrulla.activarAlerta();
        patrulla.mostrarInformacion();
    }
}