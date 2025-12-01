package br.feevale.model;

public class Atendimento implements Atualizavel {

    private int numero;
    private String status;
    private Pedido pedido;

    public Atendimento(int numero, Pedido pedido) {
        this.numero = numero;
        this.pedido = pedido;
        this.status = "Recebido";
    }

    public int getNumero() {
        return numero;
    }

    public String getStatus() {
        return status;
    }

    public Pedido getPedido() {
        return pedido;
    }

    @Override
    public void atualizarStatus(String novoStatus) {
        this.status = novoStatus;
    }

    @Override
    public String toString() {
        return "#" + numero + " - " + status + " - " +
                "R$ " + String.format("%.2f", pedido.getTotal());
    }

    public String getValorFormatado() {
    return "R$ " + String.format("%.2f", pedido.getTotal());
    }

}
