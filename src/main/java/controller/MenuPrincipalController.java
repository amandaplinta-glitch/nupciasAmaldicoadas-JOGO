package controller;

import com.mycompany.maldicaonupcia.App;
import dao.JogadorDAO;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import model.EstadoJogo;
import model.Jogador;
import util.ConexaoBD;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Optional;

public class MenuPrincipalController {

    @FXML
    private ImageView imgFundo;

    @FXML
    private TextField txtNomeJogador;

    private final JogadorDAO jogadorDAO = new JogadorDAO();

    @FXML
    public void initialize() {
        imgFundo.setImage(App.carregarImagem("/cenario/Igr.Frente.jpg"));
        App.fecharInventario();
    }

    @FXML
    private void acaoJogar() {
        String nome = txtNomeJogador.getText() != null ? txtNomeJogador.getText().trim() : "";
        if (nome.isEmpty()) {
            App.mostrarAlerta(Alert.AlertType.WARNING, "Nome Obrigatório",
                    "Por favor, informe o nome do jogador antes de iniciar a investigação.");
            txtNomeJogador.requestFocus();
            return;
        }

        Jogador jogador;
        boolean bancoOk = true;
        try {
            ConexaoBD.inicializarTabelas();
            jogador = jogadorDAO.buscarOuCriarPorNome(nome);
        } catch (SQLException e) {
            bancoOk = false;
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setTitle("Banco de Dados Indisponível");
            confirm.setHeaderText("Não foi possível conectar ao PostgreSQL.");
            confirm.setContentText("Verifique se o banco foi criado no pgAdmin e se o usuário/senha em ConexaoBD.java estão corretos.\n\n"
                    + "Detalhe: " + e.getMessage() + "\n\n"
                    + "Deseja jogar mesmo sem salvar no banco?");
            Optional<ButtonType> resposta = confirm.showAndWait();
            if (resposta.isEmpty() || resposta.get() != ButtonType.OK) {
                return;
            }
            jogador = new Jogador(0, nome);
        }

        EstadoJogo estado = EstadoJogo.getInstancia();
        estado.setBancoDisponivel(bancoOk);
        estado.reiniciarPartida(jogador);

        try {
            App.setRoot("Gameplay");
        } catch (IOException e) {
            App.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Falha ao abrir a tela de Gameplay: " + e.getMessage());
        }
    }

    @FXML
    private void acaoRanking() {
        try {
            App.setRoot("Ranking");
        } catch (IOException e) {
            App.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Falha ao abrir Ranking: " + e.getMessage());
        }
    }

    @FXML
    private void acaoCreditos() {
        try {
            App.setRoot("Creditos");
        } catch (IOException e) {
            App.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Falha ao abrir Créditos: " + e.getMessage());
        }
    }

    @FXML
    private void acaoEncerrar() {
        App.fecharInventario();
        Platform.exit();
    }
}
