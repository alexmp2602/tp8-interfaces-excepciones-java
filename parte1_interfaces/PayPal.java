public class PayPal implements PagoConDescuento {
    private final String email;

    public PayPal(String email) {
        this.email = email;
    }

    @Override
    public double aplicarDescuento(double monto) {
        return monto * 0.95;
    }

    @Override
    public void procesarPago(double monto) {
        System.out.println("Procesando pago con PayPal de " + email + " por $" + monto);
    }
}
