package modelo;

public class Factura {
    private static int contadorId = 1;
    private int id;
    private Producto[] productos;
    private int totalProductos;
    private static final int maximo_productos = 5;

    public Factura() {
        this.id = contadorId++;
        this.productos = new Producto[maximo_productos];
        this.totalProductos = 0;
    }

    public void agregarProducto(Producto producto) {
        if (totalProductos >= maximo_productos) {
            throw new IllegalStateException(
                    "La factura #" + id + " ya tiene el maximo de 5 productos.");
        }

        for (int i = 0; i < totalProductos; i++) {
            if (productos[i].equals(producto)) {
                throw new IllegalArgumentException(
                        "El producto '" + producto.getNombre()
                                + "' ya existe en la factura.");
            }
        }
        productos[totalProductos] = producto;
        totalProductos++;
    }

    public double calcularTotal() {
        double total = 0;
        for (int i = 0; i < totalProductos; i++) {
            total += productos[i].calcularTotal();
        }
        return total;
    }

    public void mostrarResumen() {
        System.out.println(" \n Factura #" + id);
        for (int i = 0; i < totalProductos; i++) {
            System.out.println(productos[i]);
        }
        System.out.println(" \n TOTAL A PAGAR: " + calcularTotal());
    }

    public int getId() { return id; }
    public int getTotalProductos() { return totalProductos; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Factura)) return false;
        Factura otra = (Factura) obj;
        return this.id == otra.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return "Factura{id=" + id + ", productos=" + totalProductos + "}";
    }
}
