package br.edu.tds.telalogin;

import java.io.IOException;
import javafx.fxml.FXML;

public class TelaLogin {

    @FXML
    private void switchToSecondary() throws IOException {
        App.setRoot("secondary");
    }
}
