package modelo;

public abstract class Producto {
    private String nombre;
    private double precioBase;
    private int cantidad;

    public Producto(String nombre, double precioBase, int cantidad) {
        if (precioBase <= 0) {
            throw new IllegalArgumentException(
                    "El precio no puede ser negativo o cero: " + precioBase);
        }
        if (cantidad <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad no puede ser negativa o cero: " + cantidad);
        }
        this.nombre = nombre;
        this.precioBase = precioBase;
        this.cantidad = cantidad;
    }

    public abstract double calcularTotal();

    public String getNombre() { return nombre; }
    public double getPrecioBase() { return precioBase; }
    public int getCantidad() { return cantidad; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Producto)) return false;
        Producto otro = (Producto) obj;
        return this.nombre.equalsIgnoreCase(otro.nombre);
    }

    @Override
    public int hashCode() {
        return nombre.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        return nombre + " | Precio base: " + precioBase
                + " | Cantidad: " + cantidad
                + " | Total: " + calcularTotal();
    }
}



