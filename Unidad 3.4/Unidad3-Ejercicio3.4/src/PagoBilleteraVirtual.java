public class PagoBilleteraVirtual extends MedioPago {

    private String alias;
    private double limiteDiario;
    private double saldo;

    public PagoBilleteraVirtual(String titular, String moneda,
                                String alias, double limiteDiario, double saldo) {
        super(titular, moneda);
        this.alias = alias;
        this.limiteDiario = limiteDiario;
        this.saldo = saldo;
    }

    @Override
    public boolean procesarCobro(double monto) {

        if (monto > 0 && monto <= limiteDiario && monto <= saldo) {
            saldo -= monto;
            limiteDiario -= monto;
            System.out.println("Pago con billetera virtual aprobado.");
            return true;
        }

        System.out.println("Pago rechazado por saldo o límite.");
        return false;
    }
}