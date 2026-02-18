import java.util.InputMismatchException;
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
            System.out.println("8. Cambiar Estado");
            System.out.println("9. Buscar Producto por Nombre");
            System.out.println("10. Buscar Pedidos por Fecha");
            System.out.println("11. Limpiar Pedidos Cancelados");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");
            
            try {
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
                        System.out.print("ID del Pedido: "); int idEstado = sc.nextInt();
                        System.out.println("1. CONFIRMAR");
                        System.out.println("2. CANCELAR");
                        System.out.print("Elige accion: "); int accion = sc.nextInt();
                        sistema.cambiarEstadoPedido(idEstado, accion);
                        break;
                    case 9:
                        sc.nextLine();
                        System.out.print("Escribe el nombre: ");
                        String texto = sc.nextLine();
                        sistema.buscarProductoPorNombre(texto);
                        break;
                    case 10:
                        sc.nextLine();
                        System.out.print("Ingresa la fecha (dd/MM/yyyy): ");
                        String fecha = sc.nextLine();
                        sistema.listarPedidosPorFecha(fecha);
                        break;
                    case 11:
                        sistema.limpiarPedidosCancelados();
                        break;
                    case 0:
                        System.out.println("Hablamos ahorita.");
                        break;
                    default:
                        System.out.println("Opcion no valida.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Debes ingresar un numero, no texto.");
                sc.nextLine();
            } catch (ProductoNoEncontradoException | StockInsuficienteException | PedidoInvalidoException e) {
                System.out.println(" ALERTA: " + e.getMessage());
            } catch (Exception e) {
                System.out.println(" Error: " + e.getMessage());
            } finally {
                if (opcion != 0) {
                    System.out.println(" Volviendo al menu. \n");
                }
            }
        }
        sc.close();
    }
}