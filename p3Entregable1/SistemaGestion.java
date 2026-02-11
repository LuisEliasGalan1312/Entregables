public class SistemaGestion {
    private Producto[] productos;
    private Cliente[] clientes;
    private Pedido[] pedidos;
    
    private int contProd = 0;
    private int contCli = 0;
    private int contPed = 0;

    public SistemaGestion() {
        productos = new Producto[100];
        clientes = new Cliente[100];
        pedidos = new Pedido[100];
    }

    public void registrarProducto(int id, String nombre, double precio, int stock) {
        if (buscarProducto(id) == null) {
            productos[contProd++] = new Producto(id, nombre, precio, stock);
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
            
            clientes[contCli++] = nuevo;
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
            pedidos[contPed++] = new Pedido(idPedido, c);
            System.out.println("Pedido creado en estado BORRADOR.");
        } else {
            System.out.println("Cliente no encontrado.");
        }
    }

    public void agregarProductoAPedido(int idPedido, int idProd, int cant) {
        Pedido p = buscarPedido(idPedido);
        Producto prod = buscarProducto(idProd);

        if (p != null && prod != null) {
            if (prod.getStock() >= cant) {
                p.agregarProducto(prod, cant);
            } else {
                System.out.println("No hay stock suficiente. Solo quedan: " + prod.getStock());
            }
        } else {
            System.out.println("Pedido o Producto no encontrado.");
        }
    }

    public void cambiarEstadoPedido(int idPedido, int opcion) {
        Pedido p = buscarPedido(idPedido);
        if (p == null) {
            System.out.println("Pedido no encontrado.");
            return;
        }

        if (opcion == 1) {
            if (p.getEstado().equals(Pedido.BORRADOR) && p.getContadorDetalles() > 0) {
                for (int i = 0; i < p.getContadorDetalles(); i++) {
                    DetallePedido det = p.getDetalles()[i];
                    Producto prod = det.getProducto();
                    prod.setStock(prod.getStock() - det.getCantidad());
                }
                p.setEstado(Pedido.CONFIRMADO);
                System.out.println(" Pedido CONFIRMADO. Stock descontado.");
            } else {
                System.out.println(" No se puede confirmar (está vacío o ya no es borrador).");
            }
        }
        else if (opcion == 2) {
            if (p.getEstado().equals(Pedido.CONFIRMADO)) {
                for (int i = 0; i < p.getContadorDetalles(); i++) {
                    DetallePedido det = p.getDetalles()[i];
                    Producto prod = det.getProducto();
                    prod.setStock(prod.getStock() + det.getCantidad());
                }
                System.out.println(" Stock restaurado al inventario.");
            }
            p.setEstado(Pedido.CANCELADO);
            System.out.println(" Pedido marcado como CANCELADO.");
        } else {
            System.out.println("Opcion no valida.");
        }
    }

    public void verDetallePedido(int idPedido) {
        Pedido p = buscarPedido(idPedido);
        if (p != null) {
            System.out.println("\n--- PEDIDO #" + p.getId() + " [" + p.getEstado() + "] ---");
            System.out.println("Cliente: " + p.getCliente().getNombre());
            for (int i = 0; i < p.getContadorDetalles(); i++) {
                System.out.println("  " + p.getDetalles()[i].toString());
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
        for (int i = 0; i < contProd; i++) {
            System.out.println(productos[i].toString());
        }
    }
    
    public void listarPedidos() {
        System.out.println("\n--- LISTA DE PEDIDOS ---");
        for (int i = 0; i < contPed; i++) {
            Pedido p = pedidos[i];
            System.out.println("ID: " + p.getId() + " | Cliente: " + p.getCliente().getNombre() + " | Estado: " + p.getEstado());
        }
    }

    private Producto buscarProducto(int id) {
        for (int i = 0; i < contProd; i++) {
            if (productos[i].getId() == id) return productos[i];
        }
        return null;
    }

    private Cliente buscarCliente(int id) {
        for (int i = 0; i < contCli; i++) {
            if (clientes[i].getId() == id) return clientes[i];
        }
        return null;
    }

    private Pedido buscarPedido(int id) {
        for (int i = 0; i < contPed; i++) {
            if (pedidos[i].getId() == id) return pedidos[i];
        }
        return null;
    }
}