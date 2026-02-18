import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class SistemaGestion {
    private List<Producto> productos;
    private List<Cliente> clientes;
    private List<Pedido> pedidos;

    public SistemaGestion() {
        productos = new ArrayList<>();
        clientes = new ArrayList<>();
        pedidos = new ArrayList<>();
    }

    public void registrarProducto(int id, String nombre, double precio, int stock) {
        if (buscarProducto(id) == null) {
            productos.add(new Producto(id, nombre, precio, stock));
            System.out.println("Producto guardado.");
        } else {
            System.out.println("Ese ID de producto ya existe.");
        }
    }

    public void registrarCliente(int id, String nombre, int tipo) {
        if (buscarCliente(id) == null) {
            Cliente nuevo;
            if (tipo == 1) nuevo = new ClienteVIP(id, nombre);
            else nuevo = new ClienteRegular(id, nombre);
            
            clientes.add(nuevo);
            System.out.println("Cliente registrado.");
        } else {
            System.out.println("Ese ID de cliente ya esta ocupado.");
        }
    }

    public void crearPedido(int idPedido, int idCliente) {
        if (buscarPedido(idPedido) != null) {
            System.out.println("El ID del pedido ya existe.");
            return;
        }
        Cliente c = buscarCliente(idCliente);
        if (c != null) {
            pedidos.add(new Pedido(idPedido, c));
            System.out.println("Pedido creado en estado BORRADOR.");
        } else {
            System.out.println("Cliente no encontrado.");
        }
    }

    public void agregarProductoAPedido(int idPedido, int idProd, int cant)
            throws PedidoInvalidoException, ProductoNoEncontradoException, StockInsuficienteException {
        
        Pedido p = buscarPedido(idPedido);
        if (p == null) {
            throw new PedidoInvalidoException("El pedido con ID " + idPedido + " no existe.");
        }

        Producto prod = buscarProducto(idProd);
        if (prod == null) {
            throw new ProductoNoEncontradoException("El producto con ID " + idProd + " no esta registrado.");
        }

        if (prod.getStock() < cant) {
            throw new StockInsuficienteException("Stock insuficiente. Solo quedan: " + prod.getStock());
        }

        if (!p.getEstado().equals(Pedido.BORRADOR)) {
            throw new PedidoInvalidoException("No puedes agregar productos, el pedido ya no es un borrador.");
        }

        p.agregarProducto(prod, cant);
        System.out.println("Producto agregado al carrito.");
    }

    public void cambiarEstadoPedido(int idPedido, int opcion) throws PedidoInvalidoException {
        Pedido p = buscarPedido(idPedido);
        if (p == null) {
            throw new PedidoInvalidoException("Pedido no encontrado.");
        }

        if (opcion == 1) {
            if (p.getDetalles().isEmpty()) {
                throw new PedidoInvalidoException("No se puede confirmar un pedido vacio.");
            }
            if (p.getEstado().equals(Pedido.BORRADOR)) {
                
                for (DetallePedido det : p.getDetalles()) {
                    Producto prod = det.getProducto();
                    prod.setStock(prod.getStock() - det.getCantidad());
                }
                p.setEstado(Pedido.CONFIRMADO);
                System.out.println("Pedido CONFIRMADO.");
            } else {
                throw new PedidoInvalidoException("El pedido ya fue procesado antes.");
            }
        }
        else if (opcion == 2) {
            if (p.getEstado().equals(Pedido.CONFIRMADO)) {
                for (DetallePedido det : p.getDetalles()) {
                    Producto prod = det.getProducto();
                    prod.setStock(prod.getStock() + det.getCantidad());
                }
                System.out.println("Stock restaurado al inventario.");
            }
            p.setEstado(Pedido.CANCELADO);
            System.out.println("Pedido marcado como CANCELADO.");
        } else {
            System.out.println("Opcion no valida.");
        }
    }

    public void buscarProductoPorNombre(String texto) {
        System.out.println("\n--- Resultados para '" + texto + "' ---");
        boolean encontrado = false;
        String busqueda = texto.trim().toLowerCase();

        for (Producto p : productos) {
            if (p.getNombre().toLowerCase().contains(busqueda)) {
                System.out.println(p.toString());
                encontrado = true;
            }
        }
        if (!encontrado) System.out.println("No se encontraron coincidencias.");
    }

    public void listarPedidosPorFecha(String fechaBuscada) {
        System.out.println("\n--- Pedidos del dia: " + fechaBuscada + " ---");
        boolean hay = false;
        for (Pedido p : pedidos) {
            if (p.getFechaFormateada().equals(fechaBuscada)) {
                System.out.println("ID: " + p.getId() + " | Cliente: " + p.getCliente().getNombre());
                hay = true;
            }
        }
        if (!hay) System.out.println("No hay pedidos en esa fecha.");
    }

    public void limpiarPedidosCancelados() {
        Iterator<Pedido> iterador = pedidos.iterator();
        int borrados = 0;
        
        while (iterador.hasNext()) {
            Pedido p = iterador.next();
            if (p.getEstado().equals(Pedido.CANCELADO)) {
                iterador.remove();
                borrados++;
            }
        }
        System.out.println("Se eliminaron " + borrados + " pedidos cancelados.");
    }

    public void verDetallePedido(int idPedido) {
        Pedido p = buscarPedido(idPedido);
        if (p != null) {
            System.out.println("\n--- PEDIDO #" + p.getId() + " [" + p.getEstado() + "] ---");
            System.out.println("Cliente: " + p.getCliente().getNombre());
            for (DetallePedido det : p.getDetalles()) {
                System.out.println("  " + det.toString());
            }
            double sub = p.calcularSubtotal();
            double desc = p.getCliente().calcularDescuento(sub);
            System.out.println("Subtotal: " + sub);
            System.out.println("Descuento: -" + desc);
            System.out.println("TOTAL FINAL: " + (sub - desc));
        } else {
            System.out.println("Pedido no encontrado.");
        }
    }

    public void listarProductos() {
        System.out.println("\n--- LISTA DE PRODUCTOS ---");
        for (Producto p : productos) {
            System.out.println(p.toString());
        }
    }
    
    public void listarPedidos() {
        System.out.println("\n--- LISTA DE PEDIDOS ---");
        for (Pedido p : pedidos) {
            System.out.println("ID: " + p.getId() + " Cliente: " + p.getCliente().getNombre() + " Estado: " + p.getEstado());
        }
    }

    public void listarClientes() {
        System.out.println("\n--- LISTA DE CLIENTES ---");
        boolean hay = false;
        for (Cliente c : clientes) {
            String tipo = (c instanceof ClienteVIP) ? "VIP" : "Regular";
            System.out.println("ID: " + c.getId() + " Nombre: " + c.getNombre() + " Tipo: " + tipo);
            hay = true;
        }
        if (!hay) System.out.println("No hay clientes registrados.");
    }

    private Producto buscarProducto(int id) {
        for (Producto p : productos) {
            if (p.getId() == id) return p;
        }
        return null;
    }

    private Cliente buscarCliente(int id) {
        for (Cliente c : clientes) {
            if (c.getId() == id) return c;
        }
        return null;
    }

    private Pedido buscarPedido(int id) {
        for (Pedido p : pedidos) {
            if (p.getId() == id) return p;
        }
        return null;
    }
}