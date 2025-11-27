package br.feevale.view;

import br.feevale.App;
import br.feevale.model.Atendimento;
import br.feevale.model.Sessao;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;

public class TelaAlterarStatusController {

    @FXML
    private ComboBox<String> comboStatus;

    @FXML
    private Button btnSalvar;

    @FXML
    private Button btnVoltar;

    private Atendimento atendimento;

    @FXML
    private void initialize() {
        atendimento = Sessao.getAtendimentoSelecionado();

        comboStatus.getItems().addAll("Recebido", "Em preparo", "Pronto", "Entregue");

        if (atendimento != null) {
            comboStatus.setValue(atendimento.getStatus());
        }

        btnSalvar.setOnAction(e -> {
            if (atendimento != null && comboStatus.getValue() != null) {
                atendimento.atualizarStatus(comboStatus.getValue());
            }
            App.setRoot("TelaAtendimentos");
        });

        btnVoltar.setOnAction(e -> App.setRoot("TelaAtendimentos"));
    }
}
