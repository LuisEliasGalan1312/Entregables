public class Producto {
    private int id;
    private String nombre;
    private double precio;
    private int stock;

    public Producto(int id, String nombre, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        setPrecio(precio);
        setStock(stock);
    }

    public int getId() { return id; }
    
    public String getNombre() { return nombre; }

    public double getPrecio() { return precio; }
    
    public void setPrecio(double precio) {
        if (precio > 0) {
            this.precio = precio;
        } else {
            System.out.println("Error: El precio debe ser mayor a 0. Se asignó 1.0 por defecto.");
            this.precio = 1.0;
        }
    }

    public int getStock() { return stock; }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("Error: El stock no puede ser negativo. Se asignó 0.");
            this.stock = 0;
        }
    }

    @Override
    public String toString() {
        return "ID: " + id + " | " + nombre + " | RD$" + precio + " | Stock: " + stock;
    }
}