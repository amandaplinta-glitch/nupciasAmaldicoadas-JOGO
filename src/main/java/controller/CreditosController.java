package controller;

import com.mycompany.maldicaonupcia.App;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.image.ImageView;

import java.io.IOException;

/**
 * Controlador da tela de Creditos.
 */
public class CreditosController {

    @FXML
    private ImageView imgFundo;

    @FXML
    public void initialize() {
        imgFundo.setImage(App.carregarImagem("/cenario/Igr.Frente.jpg"));
    }

    @FXML
    private void acaoVoltar() {
        try {
            App.setRoot("MenuPrincipal");
        } catch (IOException e) {
            App.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Falha ao voltar ao Menu: " + e.getMessage());
        }
    }
}
