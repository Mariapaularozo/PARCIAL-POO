package modelo;

public class ProductoPerecedero extends Producto {
    private double descuento;

    public ProductoPerecedero(String nombre, double precioBase,
                              int cantidad, double descuento) {
        super(nombre, precioBase, cantidad);
        this.descuento = descuento;
    }

    @Override
    public double calcularTotal() {
        double precioConDescuento = getPrecioBase() * (1 - descuento);
        return precioConDescuento * getCantidad();
    }

    @Override
    public String toString() {
        return "Perecedero | " + super.toString()
                + " | Descuento: " + (descuento * 100) + "%";
    }
}
