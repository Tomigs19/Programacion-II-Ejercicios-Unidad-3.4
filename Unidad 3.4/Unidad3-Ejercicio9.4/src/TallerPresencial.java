public class TallerPresencial extends Curso {

    private int numeroAula;
    private String direccion;

    public TallerPresencial(String nombreCurso, int horasTotales, double precioBase,
                            int numeroAula, String direccion) {
        super(nombreCurso, horasTotales, precioBase);
        this.numeroAula = numeroAula;
        this.direccion = direccion;
    }

    @Override
    public boolean inscribirAlumno(String nombreAlumno) {
        System.out.println(nombreAlumno + " se inscribió al taller presencial.");
        System.out.println("Aula: " + numeroAula);
        return true;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Aula: " + numeroAula);
        System.out.println("Dirección: " + direccion);
    }
}