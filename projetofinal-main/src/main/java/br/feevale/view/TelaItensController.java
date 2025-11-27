package br.feevale.view;

import br.feevale.App;
import br.feevale.model.Bebida;
import br.feevale.model.Lanche;
import br.feevale.model.Sessao;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class TelaItensController {

    // Expresso
    @FXML private Button btnMaisExpresso;
    @FXML private Button btnMenosExpresso;
    @FXML private Label lblQtdExpresso;

    // Cappuccino
    @FXML private Button btnMaisCappuccino;
    @FXML private Button btnMenosCappuccino;
    @FXML private Label lblQtdCappuccino;

    // Croissant
    @FXML private Button btnMaisCroissant;
    @FXML private Button btnMenosCroissant;
    @FXML private Label lblQtdCroissant;

    // Cookie
    @FXML private Button btnMaisCookie;
    @FXML private Button btnMenosCookie;
    @FXML private Label lblQtdCookie;

    // Navegação
    @FXML private Button btnCarrinho;
    @FXML private Button btnVoltar;

    // Contadores locais para exibir na tela
    private int qtdExpresso = 0;
    private int qtdCappuccino = 0;
    private int qtdCroissant = 0;
    private int qtdCookie = 0;

    @FXML
    private void initialize() {
        // Inicia labels
        atualizarLabels();

        // Café Expresso
        btnMaisExpresso.setOnAction(e -> {
            qtdExpresso++;
            atualizarLabels();
            Sessao.getPedidoAtual().adicionarItem(
                    new Bebida("Café Expresso", 8.0, "Café", "P")
            );
        });

        btnMenosExpresso.setOnAction(e -> {
            if (qtdExpresso > 0) {
                qtdExpresso--;
                atualizarLabels();
                Sessao.getPedidoAtual().removerUmaUnidade("Café Expresso");
            }
        });

        // Cappuccino
        btnMaisCappuccino.setOnAction(e -> {
            qtdCappuccino++;
            atualizarLabels();
            Sessao.getPedidoAtual().adicionarItem(
                    new Bebida("Cappuccino", 12.0, "Café", "M")
            );
        });

        btnMenosCappuccino.setOnAction(e -> {
            if (qtdCappuccino > 0) {
                qtdCappuccino--;
                atualizarLabels();
                Sessao.getPedidoAtual().removerUmaUnidade("Cappuccino");
            }
        });

        // Croissant
        btnMaisCroissant.setOnAction(e -> {
            qtdCroissant++;
            atualizarLabels();
            Sessao.getPedidoAtual().adicionarItem(
                    new Lanche("Croissant", 9.0, "Salgado", "Unidade")
            );
        });

        btnMenosCroissant.setOnAction(e -> {
            if (qtdCroissant > 0) {
                qtdCroissant--;
                atualizarLabels();
                Sessao.getPedidoAtual().removerUmaUnidade("Croissant");
            }
        });

        // Cookie
        btnMaisCookie.setOnAction(e -> {
            qtdCookie++;
            atualizarLabels();
            Sessao.getPedidoAtual().adicionarItem(
                    new Lanche("Cookie", 6.0, "Doce", "Unidade")
            );
        });

        btnMenosCookie.setOnAction(e -> {
            if (qtdCookie > 0) {
                qtdCookie--;
                atualizarLabels();
                Sessao.getPedidoAtual().removerUmaUnidade("Cookie");
            }
        });

        // Navegação
        btnCarrinho.setOnAction(e -> App.setRoot("TelaCarrinho"));
        btnVoltar.setOnAction(e -> App.setRoot("TelaInicial"));
    }

    private void atualizarLabels() {
        lblQtdExpresso.setText(String.valueOf(qtdExpresso));
        lblQtdCappuccino.setText(String.valueOf(qtdCappuccino));
        lblQtdCroissant.setText(String.valueOf(qtdCroissant));
        lblQtdCookie.setText(String.valueOf(qtdCookie));
    }
}
