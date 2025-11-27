package br.feevale.model;

public class Sessao {

    private static Pedido pedidoAtual;
    private static final Estabelecimento estabelecimento = new Estabelecimento();
    private static Atendimento atendimentoSelecionado;

    public static Pedido getPedidoAtual() {
        if (pedidoAtual == null) {
            pedidoAtual = new Pedido();
        }
        return pedidoAtual;
    }

    public static void limparPedidoAtual() {
        pedidoAtual = null;
    }

    public static Estabelecimento getEstabelecimento() {
        return estabelecimento;
    }

    public static Atendimento getAtendimentoSelecionado() {
        return atendimentoSelecionado;
    }

    public static void setAtendimentoSelecionado(Atendimento atendimento) {
        atendimentoSelecionado = atendimento;
    }
}
