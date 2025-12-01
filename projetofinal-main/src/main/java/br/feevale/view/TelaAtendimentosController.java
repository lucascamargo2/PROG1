package br.feevale.view;

import javafx.scene.control.cell.PropertyValueFactory;

import br.feevale.App;
import br.feevale.model.Atendimento;
import br.feevale.model.Sessao;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class TelaAtendimentosController {

    @FXML private TableView<Atendimento> tabelaAtendimentos;
    @FXML private TableColumn<Atendimento, Integer> colNumero;
    @FXML private TableColumn<Atendimento, String> colStatus;
    @FXML private TableColumn<Atendimento, String> colTotal;

    @FXML private Button btnAlterarStatus;
    @FXML private Button btnVoltar;

    
    
    @FXML
    public void initialize() {

        colNumero.setCellValueFactory(new PropertyValueFactory<>("numero"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("valorFormatado"));

        tabelaAtendimentos.getItems().setAll(
                Sessao.getEstabelecimento().listarAtendimentos()
        );

        btnAlterarStatus.setOnAction(e -> {
            Atendimento a = tabelaAtendimentos.getSelectionModel().getSelectedItem();
            if (a != null) {
                Sessao.setAtendimentoSelecionado(a);
                App.setRoot("TelaAlterarStatus");
            }
        });

        btnVoltar.setOnAction(e -> App.setRoot("TelaInicial"));
    }
}
