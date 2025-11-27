module br.feevale {
    requires javafx.controls;
    requires javafx.fxml;

    opens br.feevale to javafx.fxml;
    opens br.feevale.view to javafx.fxml;
    opens br.feevale.model to javafx.base;

    exports br.feevale;
    exports br.feevale.view;
    exports br.feevale.model;
}
