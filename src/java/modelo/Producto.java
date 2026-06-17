package modelo;

public class Producto {
    private int id;
    private String nombre;
    private int cantidad;
    private double precio;

    public Producto() {}
    public Producto(int id, String nombre, int cantidad, double precio) {
        this.id = id; this.nombre = nombre; this.cantidad = cantidad; this.precio = precio;
    }
    public Producto(String nombre, int cantidad, double precio) {
        this.nombre = nombre; this.cantidad = cantidad; this.precio = precio;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String n) { this.nombre = n; }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int c) { this.cantidad = c; }
    public double getPrecio() { return precio; }
    public void setPrecio(double p) { this.precio = p; }
}
