import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SistemaGestion sistema = new SistemaGestion();
        Scanner sc = new Scanner(System.in);
        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n--- Sistema de Gestion de Pedidos ---");
            System.out.println("1. Registrar Producto");
            System.out.println("2. Registrar Cliente");
            System.out.println("3. Crear Pedido");
            System.out.println("4. Agregar Producto a Pedido");
            System.out.println("5. Ver Detalle de Pedido");
            System.out.println("6. Listar Productos");
            System.out.println("7. Listar Pedidos");
            System.out.println("8. Cambiar Estado ");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");
            
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("ID: "); int pid = sc.nextInt();
                    System.out.print("Nombre: "); String pnom = sc.next();
                    System.out.print("Precio: "); double ppre = sc.nextDouble();
                    System.out.print("Stock: "); int pstock = sc.nextInt();
                    sistema.registrarProducto(pid, pnom, ppre, pstock);
                    break;
                case 2:
                    System.out.print("ID: "); int cid = sc.nextInt();
                    System.out.print("Nombre: "); String cnom = sc.next();
                    System.out.print("Tipo (1=VIP, 2=Regular): "); int tipo = sc.nextInt();
                    sistema.registrarCliente(cid, cnom, tipo);
                    break;
                case 3:
                    System.out.print("ID Nuevo Pedido: "); int pedid = sc.nextInt();
                    System.out.print("ID Cliente: "); int pedcid = sc.nextInt();
                    sistema.crearPedido(pedid, pedcid);
                    break;
                case 4:
                    System.out.print("ID Pedido: "); int addPid = sc.nextInt();
                    System.out.print("ID Producto: "); int addPrid = sc.nextInt();
                    System.out.print("Cantidad: "); int cant = sc.nextInt();
                    sistema.agregarProductoAPedido(addPid, addPrid, cant);
                    break;
                case 5:
                    System.out.print("ID Pedido a ver: ");
                    sistema.verDetallePedido(sc.nextInt());
                    break;
                case 6:
                    sistema.listarProductos();
                    break;
                case 7:
                    sistema.listarPedidos();
                    break;
                case 8:
                    System.out.print("ID del Pedido: ");
                    int idEstado = sc.nextInt();
                    System.out.println("1. CONFIRMAR");
                    System.out.println("2. CANCELAR");
                    System.out.print("Elige accion: ");
                    int accion = sc.nextInt();
                    sistema.cambiarEstadoPedido(idEstado, accion);
                    break;
                case 0:
                    System.out.println("Hablamos ahorita.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        }
        sc.close();
    }
}