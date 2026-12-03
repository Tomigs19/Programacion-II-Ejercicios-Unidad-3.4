public class PersonalUniversitario {

    protected String nombre;
    protected String legajo;
    protected int antiguedadAnios;

    public PersonalUniversitario(String nombre, String legajo, int antiguedadAnios) {
        this.nombre = nombre;
        this.legajo = legajo;
        this.antiguedadAnios = antiguedadAnios;
    }

    public double calcularSalario() {
        return 500000 + antiguedadAnios * 10000;
    }

    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Legajo: " + legajo);
        System.out.println("Antigüedad: " + antiguedadAnios + " años");
    }
}