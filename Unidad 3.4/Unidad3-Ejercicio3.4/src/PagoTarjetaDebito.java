public class PagoTarjetaDebito extends MedioPago {

    private String numeroTarjeta;
    private String claveInterbancaria;
    private double saldo;

    public PagoTarjetaDebito(String titular, String moneda,
                             String numeroTarjeta, String claveInterbancaria,
                             double saldo) {
        super(titular, moneda);
        this.numeroTarjeta = numeroTarjeta;
        this.claveInterbancaria = claveInterbancaria;
        this.saldo = saldo;
    }

    @Override
    public boolean procesarCobro(double monto) {

        if (monto > 0 && saldo >= monto) {
            saldo -= monto;
            System.out.println("Pago con tarjeta aprobado.");
            return true;
        }

        System.out.println("Pago con tarjeta rechazado.");
        return false;
    }
}