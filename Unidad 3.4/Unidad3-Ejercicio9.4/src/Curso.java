public class Curso {

    protected String nombreCurso;
    protected int horasTotales;
    protected double precioBase;

    public Curso(String nombreCurso, int horasTotales, double precioBase) {
        this.nombreCurso = nombreCurso;
        this.horasTotales = horasTotales;
        this.precioBase = precioBase;
    }

    public double calcularCostoFinal() {
        return precioBase * 0.9;
    }

    public boolean inscribirAlumno(String nombreAlumno) {
        System.out.println(nombreAlumno + " se inscribió en " + nombreCurso);
        return true;
    }

    public void mostrarInformacion() {
        System.out.println("Curso: " + nombreCurso);
        System.out.println("Horas: " + horasTotales);
        System.out.println("Precio final: $" + calcularCostoFinal());
    }
}