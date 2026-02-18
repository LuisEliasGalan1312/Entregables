public class ClienteVIP extends Cliente {
    public ClienteVIP(int id, String nombre) {
        super(id, nombre);
    }

    @Override
    public double calcularDescuento(double subtotal) {
        return subtotal * 0.10;
    }
}