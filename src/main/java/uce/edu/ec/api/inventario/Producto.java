package uce.edu.ec.api.inventario;

public class Producto {
    private String sku;
    private String nombre;
    private int cantidad;

    public Producto(String sku, String nombre, int cantidad) {
        this.sku = sku;
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    // Getters 
    public String getSku() { return sku; }
    public String getNombre() { return nombre; }
    public int getCantidad() { return cantidad; }
    // setters
    public void setSku(String sku) { this.sku = sku; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    // toString 
    @Override
    public String toString() {
        return "Producto{sku='" + sku + "', nombre='" + nombre + "', cantidad=" + cantidad + "}";
    }

}
