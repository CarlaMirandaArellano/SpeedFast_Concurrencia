package shared;

import model.Pedido;
import java.util.LinkedList;
import java.util.Queue;

public class ZonaDeCarga {

    private Queue<Pedido> pedidos = new LinkedList<>();

    public synchronized void agregarPedido(Pedido pedido) {
        pedidos.add(pedido);
        System.out.println(" Pedido agregado: " + pedido);
        notifyAll(); // despierta repartidores en espera
    }

    public synchronized Pedido retirarPedido() {
        while (pedidos.isEmpty()) {
            try {
                wait(); // espera hasta que haya pedidos
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        return pedidos.poll(); // saca UN pedido de forma segura
    }

    public synchronized boolean hayPedidos() {
        return !pedidos.isEmpty();
    }
}
