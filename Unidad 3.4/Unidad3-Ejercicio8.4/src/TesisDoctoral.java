import java.util.ArrayList;

public class TesisDoctoral extends PublicacionAcademica {

    private String nombreDirector;
    private String universidad;

    public TesisDoctoral(String titulo, String fechaPublicacion,
                         ArrayList<String> autores,
                         String nombreDirector, String universidad) {
        super(titulo, fechaPublicacion, autores);
        this.nombreDirector = nombreDirector;
        this.universidad = universidad;
    }

    @Override
    public String generarCitacion() {
        return autores + " (" + fechaPublicacion + "). " + titulo +
                ". Tesis doctoral dirigida por " + nombreDirector +
                ", " + universidad + ".";
    }
}