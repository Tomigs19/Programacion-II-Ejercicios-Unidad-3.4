import java.util.ArrayList;

public class ArticuloIndexado extends PublicacionAcademica {

    private double factorImpacto;
    private String cuartil;

    public ArticuloIndexado(String titulo, String fechaPublicacion,
                            ArrayList<String> autores,
                            double factorImpacto, String cuartil) {
        super(titulo, fechaPublicacion, autores);
        this.factorImpacto = factorImpacto;
        this.cuartil = cuartil;
    }

    @Override
    public boolean validarIndexacion() {
        return factorImpacto > 0 && cuartil != null;
    }

    @Override
    public String generarCitacion() {
        return autores + " (" + fechaPublicacion + "). " + titulo +
                ". Factor de impacto: " + factorImpacto +
                ". Cuartil: " + cuartil;
    }
}