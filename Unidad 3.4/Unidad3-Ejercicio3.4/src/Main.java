import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<MedioPago> medios = new ArrayList<>();

        medios.add(new PagoTarjetaDebito(
                "Juan", "ARS", "123456789", "CBU001", 100000));

        medios.add(new PagoCriptomoneda(
                "Pedro", "BTC", "WALLET001", "Bitcoin"));

        medios.add(new PagoBilleteraVirtual(
                "Ana", "ARS", "ana.mp", 50000, 80000));

        for (MedioPago medio : medios) {
            System.out.println("\nProcesando pago:");
            medio.procesarCobro(10000);
        }
    }
}.4