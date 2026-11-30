package test.Observer;

import model.Categoria;
import model.Producto;
import model.Proveedor;
import observer.AlertaObserver;
import observer.RegistroCambioStockObserver;

public class PruebaObserver {

    public static void main(String[] args) {

        // Creamos un producto de prueba.
        Categoria categoria = new Categoria(0, "Alimentos");
        Proveedor proveedor = new Proveedor(0, "Proveedor de prueba", null);

        Producto producto = new Producto(
                0,
                "Producto de prueba",
                1000.0,
                categoria,
                proveedor,
                8,
                5
        );

        // Creamos los dos observadores.
        AlertaObserver alertas = new AlertaObserver();
        RegistroCambioStockObserver registro = new RegistroCambioStockObserver();

        // Registramos ambos observadores.
        producto.getStock().agregarObserver(alertas);
        producto.getStock().agregarObserver(registro);

        // Simulamos una salida de stock.
        System.out.println("PRUEBA DEL PATRÓN OBSERVER");
        System.out.println("Stock inicial: 8");
        System.out.println("Stock mínimo: 5");
        System.out.println("----------------------------");

        producto.getStock().registrarSalida(3);
    }
}