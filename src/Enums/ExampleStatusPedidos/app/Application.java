package Enums.ExampleStatusPedidos.app;

import Enums.ExampleStatusPedidos.Entities.Pedido;
import Enums.ExampleStatusPedidos.Enums.StatusDePedido;

import java.util.Date;

public class Application {

    public static void main(String[] args) {
        Pedido pedido = new Pedido(1, new Date(), StatusDePedido.ENTREGUE);
        System.out.println(pedido);
    }

}
