package br.feevale.view;

import br.feevale.App;
import br.feevale.model.*;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class TelaPagamentoController {

    @FXML private VBox boxResumo;
    @FXML private Label lblTotal;
    @FXML private Label lblNumeroPedido;
    @FXML private Button btnInicio;

    @FXML
    public void initialize() {
        carregarResumo();
        btnInicio.setOnAction(e -> App.setRoot("TelaInicial"));
    }

    private void carregarResumo() {

        // o pedido já foi registrado antes de vir pra cá
        Atendimento atendimento = Sessao.getEstabelecimento().ultimoAtendimento();

        if (atendimento == null) {
            lblTotal.setText("Nenhum pedido encontrado.");
            return;
        }

        lblNumeroPedido.setText("Pedido nº " + atendimento.getNumero());

        Pedido pedido = atendimento.getPedido();

        if (pedido.getItens().isEmpty()) {
            lblTotal.setText("Nenhum item no pedido.");
            return;
        }

        boxResumo.getChildren().clear();

        // lista os itens com estilo
        for (ItemPedido ip : pedido.getItens()) {

            String texto = String.format(
                "%s   •  %dx   •  R$ %.2f",
                ip.getItem().getNome(),
                ip.getQuantidade(),
                ip.getSubtotal()
            );

            Label linha = new Label(texto);
            linha.setStyle("-fx-font-size: 16; -fx-text-fill: #1b3d1b;");

            boxResumo.getChildren().add(linha);
        }

        lblTotal.setText(
            "Total: R$ " + String.format("%.2f", pedido.getTotal())
        );
    }
}
