public abstract class Cliente {
    private int id;
    private String nombre;

    public Cliente(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }

    public final void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            this.nombre = "Cliente_Sin_Nombre";
            System.out.println(" El nombre del cliente no puede estar vacio.");
        } else {
            this.nombre = nombre.trim();
        }
    }

    public abstract double calcularDescuento(double subtotal);
}