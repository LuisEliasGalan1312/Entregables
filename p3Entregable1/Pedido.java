public class Pedido {
    private int id;
    private Cliente cliente;
    private String estado;
    private DetallePedido[] detalles;
    private int contadorDetalles;

    public static final String BORRADOR = "BORRADOR";
    public static final String CONFIRMADO = "CONFIRMADO";
    public static final String CANCELADO = "CANCELADO";

    public Pedido(int id, Cliente cliente) {
        this.id = id;
        this.cliente = cliente;
        this.estado = BORRADOR;
        this.detalles = new DetallePedido[20];
        this.contadorDetalles = 0;
    }

    public void agregarProducto(Producto prod, int cantidad) {
        if (contadorDetalles < detalles.length) {
            detalles[contadorDetalles] = new DetallePedido(prod, cantidad);
            contadorDetalles++;
        }
    }

    public double calcularSubtotal() {
        double total = 0;
        for (int i = 0; i < contadorDetalles; i++) {
            total += detalles[i].getSubtotal();
        }
        return total;
    }

    public int getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public DetallePedido[] getDetalles() { return detalles; }
    public int getContadorDetalles() { return contadorDetalles; }
}