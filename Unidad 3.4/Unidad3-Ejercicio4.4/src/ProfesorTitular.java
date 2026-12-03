public class ProfesorTitular extends PersonalUniversitario {

    private int horasFrenteAlumnos;
    private String categoriaDocencia;

    public ProfesorTitular(String nombre, String legajo, int antiguedadAnios,
                           int horasFrenteAlumnos, String categoriaDocencia) {
        super(nombre, legajo, antiguedadAnios);
        this.horasFrenteAlumnos = horasFrenteAlumnos;
        this.categoriaDocencia = categoriaDocencia;
    }

    @Override
    public double calcularSalario() {
        return super.calcularSalario() + horasFrenteAlumnos * 15000;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Categoría: " + categoriaDocencia);
        System.out.println("Horas frente a alumnos: " + horasFrenteAlumnos);
        System.out.println("Salario: $" + calcularSalario());
    }
}