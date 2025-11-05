public class MainEcommerce {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Alex", "alex@mail.com");
        Pedido pedido = new Pedido(cliente);

        pedido.agregarProducto(new Producto("Mouse", 5000));
        pedido.agregarProducto(new Producto("Teclado", 8000));
        pedido.mostrarPedido();

        PagoConDescuento pago = new TarjetaCredito("Alex Pereyra");
        double totalConDescuento = pago.aplicarDescuento(pedido.calcularTotal());
        pago.procesarPago(totalConDescuento);

        pedido.cambiarEstado("Enviado");
    }
}
