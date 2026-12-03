public class PagoCriptomoneda extends MedioPago {

    private String direccionWallet;
    private String redBlockchain;

    public PagoCriptomoneda(String titular, String moneda,
                            String direccionWallet, String redBlockchain) {
        super(titular, moneda);
        this.direccionWallet = direccionWallet;
        this.redBlockchain = redBlockchain;
    }

    @Override
    public boolean procesarCobro(double monto) {

        if (monto > 0) {
            System.out.println("Transacción enviada a la red " + redBlockchain);
            System.out.println("Wallet: " + direccionWallet);
            return true;
        }

        System.out.println("Monto inválido.");
        return false;
    }
}