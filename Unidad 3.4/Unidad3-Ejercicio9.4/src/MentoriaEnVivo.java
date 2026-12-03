public class MentoriaEnVivo extends Curso {

    private String enlaceVideollamada;
    private int cupoMaximo;
    private int inscriptos;

    public MentoriaEnVivo(String nombreCurso, int horasTotales, double precioBase,
                          String enlaceVideollamada, int cupoMaximo) {
        super(nombreCurso, horasTotales, precioBase);
        this.enlaceVideollamada = enlaceVideollamada;
        this.cupoMaximo = cupoMaximo;
        this.inscriptos = 0;
    }

    @Override
    public boolean inscribirAlumno(String nombreAlumno) {

        if (inscriptos < cupoMaximo) {
            inscriptos++;
            System.out.println(nombreAlumno + " se inscribió en la mentoría.");
            return true;
        }

        System.out.println("No hay cupos disponibles.");
        return false;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Enlace: " + enlaceVideollamada);
        System.out.println("Inscriptos: " + inscriptos + "/" + cupoMaximo);
    }
}