public class AyudanteCatedra extends PersonalUniversitario {

    private int cantidadPracticas;

    public AyudanteCatedra(String nombre, String legajo, int antiguedadAnios,
                           int cantidadPracticas) {
        super(nombre, legajo, antiguedadAnios);
        this.cantidadPracticas = cantidadPracticas;
    }

    @Override
    public double calcularSalario() {
        return super.calcularSalario() + cantidadPracticas * 10000;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Prácticas asignadas: " + cantidadPracticas);
        System.out.println("Salario: $" + calcularSalario());
    }
}