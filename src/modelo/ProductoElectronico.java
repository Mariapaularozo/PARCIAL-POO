package modelo;

public class ProductoElectronico extends Producto {
    private static final double impuesto = 0.19;

    public ProductoElectronico(String nombre, double precioBase, int cantidad) {
        super(nombre, precioBase, cantidad);
    }

    @Override
    public double calcularTotal() {
        return getPrecioBase() * (1 + impuesto) * getCantidad();
    }

    @Override
    public String Tostring () {

    }






    @Override
    public String toString() {
        return "Electronico | " + super.toString()
                + " | Impuesto: 19%";
    }
}