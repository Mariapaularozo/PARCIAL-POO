import modelo.Factura;
import modelo.Producto;
import modelo.ProductoGeneral;
import modelo.ProductoElectronico;
import modelo.ProductoPerecedero;

public class Main {
    public static void main(String[] args) {

        // Factura que si funciona
        System.out.println("FACTURA VALIDA");
        Factura factura1 = new Factura();
        try {
            factura1.agregarProducto(new ProductoPerecedero("Yogurt", 2000, 3, 0.20));
            factura1.agregarProducto(new ProductoPerecedero("Manzanas", 1500, 4, 0.0));
            factura1.agregarProducto(new ProductoGeneral("Galletas", 4000, 2));
            factura1.agregarProducto(new ProductoGeneral("Detergente", 12000, 1));
            factura1.agregarProducto(new ProductoElectronico("Televisor", 1500000, 1));
            factura1.mostrarResumen();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Error por cantidad negativa
        System.out.println("\nCANTIDAD NEGATIVA");
        try {
            new ProductoGeneral("Azucar", 2500, -3);
        } catch (Exception e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        // Error por precio negativo
        System.out.println("\nPRECIO NEGATIVO");
        try {
            new ProductoGeneral("Arroz", -1000, 2);
        } catch (Exception e) {
            System.out.println("Error esperado: " + e.getMessage());
        }

        // Error por más de 5 productos
        System.out.println("\nFACTURA INVALIDA");
        Factura factura2 = new Factura();
        try {
            factura2.agregarProducto(new ProductoGeneral("Pan", 1200, 1));
            factura2.agregarProducto(new ProductoGeneral("Leche", 2000, 1));
            factura2.agregarProducto(new ProductoGeneral("Huevos", 500, 1));
            factura2.agregarProducto(new ProductoGeneral("Carne", 15000, 1));
            factura2.agregarProducto(new ProductoGeneral("Pollo", 12000, 1));
            factura2.agregarProducto(new ProductoGeneral("Jugo", 3000, 1));
        } catch (Exception e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
        factura2.mostrarResumen();

        // Producto duplicado
        System.out.println("\nPRODUCTO DUPLICADO");
        Factura factura3 = new Factura();
        try {
            factura3.agregarProducto(new ProductoGeneral("Cafe", 10000, 1));
            factura3.agregarProducto(new ProductoGeneral("Cafe", 10000, 2));
        } catch (Exception e) {
            System.out.println("Error esperado: " + e.getMessage());
        }
        factura3.mostrarResumen();
    }
}
