package br.feevale.view;

import br.feevale.App;
import br.feevale.model.Estabelecimento;
import br.feevale.model.ItemPedido;
import br.feevale.model.Pedido;
import br.feevale.model.Sessao;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;

public class TelaCarrinhoController {

    @FXML private ListView<String> listItens;
    @FXML private Label lblTotal;
    @FXML private Button btnRemover;
    @FXML private Button btnConfirmar;
    @FXML private Button btnVoltar;

    @FXML
    private void initialize() {
        atualizarTela();

        btnRemover.setOnAction(e -> {
            int index = listItens.getSelectionModel().getSelectedIndex();
            if (index >= 0) {

                Pedido pedido = Sessao.getPedidoAtual();
                ItemPedido selecionado = pedido.getItens().get(index);

                pedido.removerItemPedido(selecionado);
                atualizarTela();
            }
        });

        btnConfirmar.setOnAction(e -> {

            Pedido pedido = Sessao.getPedidoAtual();
            Estabelecimento est = Sessao.getEstabelecimento();

            // registra atendimento com número
            est.registrarAtendimento(pedido);

            // carrega a tela ANTES de limpar
            App.setRoot("TelaPagamento");

            // limpa depois
            Sessao.limparPedidoAtual();
        });

        btnVoltar.setOnAction(e -> App.setRoot("TelaItens"));
    }

    private void atualizarTela() {
        Pedido pedido = Sessao.getPedidoAtual();

        ObservableList<String> dados = FXCollections.observableArrayList();

        for (ItemPedido ip : pedido.getItens()) {
            String linha = String.format(
                    "%s   %dx   R$ %.2f",
                    ip.getItem().getNome(),
                    ip.getQuantidade(),
                    ip.getSubtotal()
            );
            dados.add(linha);
        }

        listItens.setItems(dados);
        lblTotal.setText(String.format("Total: R$ %.2f", pedido.getTotal()));
    }
}
