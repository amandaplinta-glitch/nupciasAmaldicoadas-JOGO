package com.mycompany.nupciasamaldicoadas;

import com.mycompany.nupciasamaldicoadas.dao.JogadorDAO;
import com.mycompany.nupciasamaldicoadas.model.Jogador;
import com.mycompany.nupciasamaldicoadas.util.SessaoJogo;
import java.io.IOException;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;

public class MenuController {
    @FXML private TextField txtNomeJogador;
    
    @FXML
    private void comecarJogo() throws IOException {
        String nome = txtNomeJogador.getText().trim();
        if (nome.isEmpty()) {
            mostrarAlerta("Atenção", "Digite o nome do Detetive antes de jogar!");
            return;
        }
        try {
            JogadorDAO dao = new JogadorDAO();
            Jogador jogador = dao.buscarOuCriar(nome);
            SessaoJogo.setJogadorAtual(jogador);
            App.setRoot("igrejaFrente");
        } catch (Exception e) {
            mostrarAlerta("Erro de Banco", "Não foi possível conectar ao PostgreSQL: " + e.getMessage());
        }
    }
    @FXML
    private void ranking() throws IOException {
        App.setRoot("ranking");
    }
    @FXML
    private void creditos() throws IOException {
        App.setRoot("creditos");
    }
    @FXML
    private void encerrar() throws IOException {
        Platform.exit();
    }
    
    private void mostrarAlerta(String titulo, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
