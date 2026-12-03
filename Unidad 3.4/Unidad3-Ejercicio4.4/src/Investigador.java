public class Investigador extends PersonalUniversitario {

    private int papersPublicados;
    private double subsidioAsignado;

    public Investigador(String nombre, String legajo, int antiguedadAnios,
                        int papersPublicados, double subsidioAsignado) {
        super(nombre, legajo, antiguedadAnios);
        this.papersPublicados = papersPublicados;
        this.subsidioAsignado = subsidioAsignado;
    }

    @Override
    public double calcularSalario() {
        return super.calcularSalario() + papersPublicados * 20000 + subsidioAsignado;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Papers publicados: " + papersPublicados);
        System.out.println("Salario: $" + calcularSalario());
    }
}