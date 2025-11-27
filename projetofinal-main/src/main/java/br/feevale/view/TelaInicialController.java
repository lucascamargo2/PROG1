package br.feevale.view;

import br.feevale.App;
import br.feevale.model.Sessao;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class TelaInicialController {

    @FXML
    private Button btnFazerPedido;

    @FXML
    private Button btnAtendimentos;

    @FXML
    private void initialize() {
        btnFazerPedido.setOnAction(e -> {
            Sessao.limparPedidoAtual();
            App.setRoot("TelaItens");
        });

        btnAtendimentos.setOnAction(e -> App.setRoot("TelaAtendimentos"));
    }
}
