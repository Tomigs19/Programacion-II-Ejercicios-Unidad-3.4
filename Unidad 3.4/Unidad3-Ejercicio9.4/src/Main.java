public class Main {
    public static void main(String[] args) {

        CursoGrabado grabado =
                new CursoGrabado("Java básico", 40, 50000,
                        "Plataforma Online", "31/12/2026");

        MentoriaEnVivo mentoria =
                new MentoriaEnVivo("Java avanzado", 20, 80000,
                        "meet.google.com/abc", 2);

        TallerPresencial taller =
                new TallerPresencial("Bases de datos", 10, 30000,
                        5, "Mendoza");

        grabado.inscribirAlumno("Juan");

        mentoria.inscribirAlumno("Pedro");
        mentoria.inscribirAlumno("Ana");
        mentoria.inscribirAlumno("Luis");

        taller.inscribirAlumno("Carlos");

        System.out.println("\nCURSO GRABADO");
        grabado.mostrarInformacion();

        System.out.println("\nMENTORÍA");
        mentoria.mostrarInformacion();

        System.out.println("\nTALLER");
        taller.mostrarInformacion();
    }
}