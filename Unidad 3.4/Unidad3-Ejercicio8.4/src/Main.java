import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<String> autores1 = new ArrayList<>();
        autores1.add("Juan Pérez");
        autores1.add("Ana Gómez");

        ArrayList<String> autores2 = new ArrayList<>();
        autores2.add("Carlos López");

        ArticuloIndexado articulo =
                new ArticuloIndexado("Inteligencia Artificial", "2026",
                        autores1, 3.5, "Q1");

        ActaCongreso acta =
                new ActaCongreso("Avances tecnológicos", "2025",
                        autores2, "Congreso de Tecnología", "Mendoza");

        TesisDoctoral tesis =
                new TesisDoctoral("Sistemas inteligentes", "2026",
                        autores2, "Dr. García", "Universidad Nacional");

        System.out.println(articulo.generarCitacion());
        System.out.println(acta.generarCitacion());
        System.out.println(tesis.generarCitacion());

        System.out.println("Artículo indexado: " + articulo.validarIndexacion());
    }
}