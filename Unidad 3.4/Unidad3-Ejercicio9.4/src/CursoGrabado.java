public class CursoGrabado extends Curso {

    private String plataforma;
    private String fechaLimiteAcceso;

    public CursoGrabado(String nombreCurso, int horasTotales, double precioBase,
                        String plataforma, String fechaLimiteAcceso) {
        super(nombreCurso, horasTotales, precioBase);
        this.plataforma = plataforma;
        this.fechaLimiteAcceso = fechaLimiteAcceso;
    }

    @Override
    public boolean inscribirAlumno(String nombreAlumno) {
        System.out.println(nombreAlumno + " se inscribió en el curso grabado.");
        System.out.println("Plataforma: " + plataforma);
        return true;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Plataforma: " + plataforma);
        System.out.println("Acceso hasta: " + fechaLimiteAcceso);
    }
}