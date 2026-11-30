package observer;

import model.Stock;

/**
 * Observador que registra los cambios realizados en el stock.
 */
public class RegistroCambioStockObserver implements Observer {

    @Override
    public void actualizar(Stock stock) {
        System.out.println(
                "REGISTRO: se actualizó el stock de "
                        + stock.getProducto().getNombre()
                        + ". Cantidad actual: "
                        + stock.getCantidadActual()
        );
    }
}