package controller;

import com.mycompany.maldicaonupcia.App;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import model.CartaCasamento;
import model.EstadoJogo;
import model.Jornal;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/**
 * Controlador do Stage separado de Inventario.
 */
public class InventarioController {

    @FXML
    private Label lblResumoInventario;
    @FXML
    private ImageView imgTelefone;
    @FXML
    private ImageView imgArma;
    @FXML
    private Label lblArmaSlot;
    @FXML
    private VBox slotArma;

    @FXML
    private VBox boxEnvelopeConteudo;
    @FXML
    private ImageView imgEnvelope;
    @FXML
    private Label lblEnvelopeVazio;

    @FXML
    private ImageView imgPrancheta;
    @FXML
    private Button btnAbrirPrancheta;

    @FXML
    private VBox painelCarta;
    @FXML
    private ImageView imgFundoCarta;
    @FXML
    private Label lblTituloCarta;
    @FXML
    private Label lblTextoCarta;

    @FXML
    private VBox painelPrancheta;
    @FXML
    private Button btnJornal1;
    @FXML
    private Button btnJornal2;
    @FXML
    private Button btnJornal3;
    @FXML
    private Button btnJornal4;
    @FXML
    private Button btnJornal5;
    @FXML
    private Label lblJornalData;
    @FXML
    private Label lblJornalManchete;
    @FXML
    private Label lblJornalCorpo;

    @FXML
    private StackPane painelLojaContainer;

    private List<Button> botoesJornais;

    @FXML
    public void initialize() {
        imgTelefone.setImage(App.carregarImagem("/itens/TELEFONE.png"));
        imgEnvelope.setImage(App.carregarImagem("/itens/ENVELOPE.png"));
        imgPrancheta.setImage(App.carregarImagem("/itens/PRANCHETA.png"));
        imgFundoCarta.setImage(App.carregarImagem("/itens/fundo_carta.jpg"));

        botoesJornais = Arrays.asList(btnJornal1, btnJornal2, btnJornal3, btnJornal4, btnJornal5);

        EstadoJogo.getInstancia().setListenerInventario(this::atualizarInventario);
        atualizarInventario();
    }

    public void atualizarInventario() {
        EstadoJogo estado = EstadoJogo.getInstancia();
        lblResumoInventario.setText("Saldo: " + App.formatarDinheiro(estado.getSaldo())
                + " | Jornais: " + estado.getJornaisColetados().size() + "/5");

        // Arma
        if (estado.getArmaEquipada() != null) {
            imgArma.setImage(App.carregarImagem(estado.getArmaEquipada().getCaminhoImagem()));
            lblArmaSlot.setText(estado.getArmaEquipada().getNome());
            slotArma.setStyle("-fx-background-color: #f4ece1; -fx-border-color: #8c6239; -fx-border-width: 2; -fx-border-radius: 10; -fx-background-radius: 10; -fx-padding: 10;");
        } else {
            imgArma.setImage(null);
            lblArmaSlot.setText("Espaço Vazio");
            slotArma.setStyle("-fx-background-color: #e6ddd0; -fx-border-color: #9c8c78; -fx-border-style: dashed; -fx-border-width: 2; -fx-border-radius: 10; -fx-background-radius: 10; -fx-padding: 10;");
        }

        // Envelope (visivel apenas ao acionar "Preparar Casamento")
        boolean mostrarEnvelope = estado.isCasamentoEmPreparacao();
        boxEnvelopeConteudo.setVisible(mostrarEnvelope);
        boxEnvelopeConteudo.setManaged(mostrarEnvelope);
        lblEnvelopeVazio.setVisible(!mostrarEnvelope);
        lblEnvelopeVazio.setManaged(!mostrarEnvelope);

        // Prancheta
        int qtdJornais = estado.getJornaisColetados().size();
        btnAbrirPrancheta.setText("Ver Jornais (" + qtdJornais + "/5)");
    }

    @FXML
    private void acaoAbrirCarta() {
        EstadoJogo estado = EstadoJogo.getInstancia();
        if (!estado.isCasamentoEmPreparacao()) {
            return;
        }
        CartaCasamento carta = estado.getCartaAtual();
        lblTituloCarta.setText(carta.getTitulo());
        lblTextoCarta.setText(carta.getTexto());
        painelCarta.setVisible(true);
        painelCarta.setManaged(true);
    }

    @FXML
    private void acaoFecharCarta() {
        painelCarta.setVisible(false);
        painelCarta.setManaged(false);
    }

    @FXML
    private void acaoAbrirPrancheta() {
        List<Jornal> coletados = EstadoJogo.getInstancia().getJornaisColetados();
        if (coletados.isEmpty()) {
            App.mostrarAlerta(Alert.AlertType.INFORMATION, "Prancheta Vazia",
                    "Você ainda não coletou nenhum jornal. Conclua casamentos de forma correta ou parcial para obter pistas!");
            return;
        }

        for (int i = 0; i < botoesJornais.size(); i++) {
            boolean desbloqueado = i < coletados.size();
            botoesJornais.get(i).setDisable(!desbloqueado);
        }
        exibirJornal(0);
        painelPrancheta.setVisible(true);
        painelPrancheta.setManaged(true);
    }

    private void exibirJornal(int indice) {
        List<Jornal> coletados = EstadoJogo.getInstancia().getJornaisColetados();
        if (indice >= 0 && indice < coletados.size()) {
            Jornal j = coletados.get(indice);
            lblJornalData.setText("Jornal " + j.getNumero() + " — " + j.getVeiculoEData());
            lblJornalManchete.setText(j.getManchete());
            lblJornalCorpo.setText(j.getCorpo());
        }
    }

    @FXML
    private void acaoSelecionarJornal1() {
        exibirJornal(0);
    }

    @FXML
    private void acaoSelecionarJornal2() {
        exibirJornal(1);
    }

    @FXML
    private void acaoSelecionarJornal3() {
        exibirJornal(2);
    }

    @FXML
    private void acaoSelecionarJornal4() {
        exibirJornal(3);
    }

    @FXML
    private void acaoSelecionarJornal5() {
        exibirJornal(4);
    }

    @FXML
    private void acaoFecharPrancheta() {
        painelPrancheta.setVisible(false);
        painelPrancheta.setManaged(false);
    }

    @FXML
    private void acaoAbrirTelefone() {
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("/fxml/Loja.fxml"));
            Parent lojaNode = loader.load();
            LojaController lojaController = loader.getController();
            lojaController.setOnFechar(this::fecharLoja);

            painelLojaContainer.getChildren().setAll(lojaNode);
            painelLojaContainer.setVisible(true);
            painelLojaContainer.setManaged(true);
        } catch (IOException e) {
            App.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível abrir a Loja: " + e.getMessage());
        }
    }

    private void fecharLoja() {
        painelLojaContainer.setVisible(false);
        painelLojaContainer.setManaged(false);
        painelLojaContainer.getChildren().clear();
        atualizarInventario();
    }
}
