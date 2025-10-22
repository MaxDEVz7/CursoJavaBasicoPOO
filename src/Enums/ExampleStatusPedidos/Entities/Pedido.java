package Enums.ExampleStatusPedidos.Entities;

import Enums.ExampleStatusPedidos.Enums.StatusDePedido;

import java.util.Date;

public class Pedido {

    private Integer id;
    private Date data;
    private StatusDePedido status;

    @Override
    public String toString() {
        return "Pedido{" +
                "id=" + id +
                ", data=" + data +
                ", status=" + status +
                '}';
    }

    public Pedido(Integer id, Date data, StatusDePedido status) {
        this.id = id;
        this.data = data;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public StatusDePedido getStatus() {
        return status;
    }

    public void setStatus(StatusDePedido status) {
        this.status = status;
    }
}
