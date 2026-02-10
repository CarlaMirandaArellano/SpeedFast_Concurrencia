import concurrency.Repartidor;
import model.Pedido;
import shared.ZonaDeCarga;

public class Main {

    public static void main(String[] args) {

        ZonaDeCarga zonaDeCarga = new ZonaDeCarga();

        // Agregar pedidos
        for (int i = 1; i <= 5; i++) {
            zonaDeCarga.agregarPedido(
                    new Pedido(i, "Dirección " + i)
            );
        }

        // Crear repartidores
        Thread r1 = new Thread(new Repartidor("Lorena", zonaDeCarga));
        Thread r2 = new Thread(new Repartidor("Ignacio", zonaDeCarga));
        Thread r3 = new Thread(new Repartidor("Constanza", zonaDeCarga));

        r1.start();
        r2.start();
        r3.start();

        try {
            r1.join();
            r2.join();
            r3.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Todos los pedidos han sido entregados correctamente");
    }
}
