import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Pedido {
    public static final String BORRADOR = "BORRADOR";
    public static final String CONFIRMADO = "CONFIRMADO";
    public static final String CANCELADO = "CANCELADO";

    private int id;
    private Cliente cliente;
    private String estado;
    private List<DetallePedido> detalles;
    private Date fechaCreacion;

    public Pedido(int id, Cliente cliente) {
        this.id = id;
        this.cliente = cliente;
        this.estado = BORRADOR;
        this.detalles = new ArrayList<>();
        this.fechaCreacion = new Date();
    }

    public void agregarProducto(Producto prod, int cantidad) {
        detalles.add(new DetallePedido(prod, cantidad));
    }

    public double calcularSubtotal() {
        double total = 0;
        for (DetallePedido det : detalles) {
            total += det.getSubtotal();
        }
        return total;
    }

    public String getFechaFormateada() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        return sdf.format(fechaCreacion);
    }

    public int getId() { return id; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public List<DetallePedido> getDetalles() { return detalles; }
    public Cliente getCliente() { return cliente; }
}