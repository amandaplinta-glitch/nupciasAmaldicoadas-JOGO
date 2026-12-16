package controller;

import com.mycompany.maldicaonupcia.App;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import model.Arma;
import model.CartaCasamento;
import model.EstadoJogo;
import model.Jornal;
import model.OpcaoDecoracao;
import model.RepositorioJogo;

import java.util.List;

/**
 * Controlador da tela de Loja (Wedding TLP) exibida no Telefone.
 */
public class LojaController {

    @FXML
    private Label lblSaldoLoja;
    @FXML
    private Label lblAvisoCenario;
    @FXML
    private VBox boxCenarios;

    @FXML
    private HBox cardCenario1;
    @FXML
    private HBox cardCenario2;
    @FXML
    private HBox cardCenario3;
    @FXML
    private ImageView imgCenario1;
    @FXML
    private ImageView imgCenario2;
    @FXML
    private ImageView imgCenario3;
    @FXML
    private Label lblNomeCenario1;
    @FXML
    private Label lblNomeCenario2;
    @FXML
    private Label lblNomeCenario3;
    @FXML
    private Label lblPrecoCenario1;
    @FXML
    private Label lblPrecoCenario2;
    @FXML
    private Label lblPrecoCenario3;

    @FXML
    private VBox cardArma1;
    @FXML
    private VBox cardArma2;
    @FXML
    private VBox cardArma3;
    @FXML
    private ImageView imgArma1;
    @FXML
    private ImageView imgArma2;
    @FXML
    private ImageView imgArma3;
    @FXML
    private Label lblNomeArma1;
    @FXML
    private Label lblNomeArma2;
    @FXML
    private Label lblNomeArma3;
    @FXML
    private Label lblPrecoArma1;
    @FXML
    private Label lblPrecoArma2;
    @FXML
    private Label lblPrecoArma3;

    @FXML
    private Label lblSelecaoAtual;
    @FXML
    private Button btnFinalizarCompra;

    private OpcaoDecoracao cenarioSelecionado;
    private Arma armaSelecionada;
    private Runnable onFechar;

    @FXML
    public void initialize() {
        carregarDadosLoja();
    }

    public void setOnFechar(Runnable onFechar) {
        this.onFechar = onFechar;
    }

    private void carregarDadosLoja() {
        EstadoJogo estado = EstadoJogo.getInstancia();
        lblSaldoLoja.setText("Saldo: " + App.formatarDinheiro(estado.getSaldo()));

        boolean emPreparacao = estado.isCasamentoEmPreparacao();
        boxCenarios.setVisible(emPreparacao);
        boxCenarios.setManaged(emPreparacao);
        lblAvisoCenario.setVisible(!emPreparacao);
        lblAvisoCenario.setManaged(!emPreparacao);

        if (emPreparacao) {
            CartaCasamento carta = estado.getCartaAtual();
            List<OpcaoDecoracao> opcoes = carta.getOpcoes();
            preencherCenario(opcoes.get(0), imgCenario1, lblNomeCenario1, lblPrecoCenario1);
            preencherCenario(opcoes.get(1), imgCenario2, lblNomeCenario2, lblPrecoCenario2);
            preencherCenario(opcoes.get(2), imgCenario3, lblNomeCenario3, lblPrecoCenario3);
        }

        List<Arma> armas = RepositorioJogo.getArmas();
        preencherArma(armas.get(0), imgArma1, lblNomeArma1, lblPrecoArma1);
        preencherArma(armas.get(1), imgArma2, lblNomeArma2, lblPrecoArma2);
        preencherArma(armas.get(2), imgArma3, lblNomeArma3, lblPrecoArma3);

        atualizarSelecaoVisual();
    }

    private void preencherCenario(OpcaoDecoracao op, ImageView img, Label lblNome, Label lblPreco) {
        img.setImage(App.carregarImagem(op.getCaminhoImagem()));
        lblNome.setText(op.getTitulo());
        lblPreco.setText("Preço: " + App.formatarDinheiro(op.getCusto()));
    }

    private void preencherArma(Arma arma, ImageView img, Label lblNome, Label lblPreco) {
        img.setImage(App.carregarImagem(arma.getCaminhoImagem()));
        lblNome.setText(arma.getNome());
        lblPreco.setText(App.formatarDinheiro(arma.getPreco()));
    }

    @FXML
    private void selecionarCenario1() {
        selecionarCenarioIndice(0);
    }

    @FXML
    private void selecionarCenario2() {
        selecionarCenarioIndice(1);
    }

    @FXML
    private void selecionarCenario3() {
        selecionarCenarioIndice(2);
    }

    private void selecionarCenarioIndice(int indice) {
        if (!EstadoJogo.getInstancia().isCasamentoEmPreparacao()) {
            return;
        }
        cenarioSelecionado = EstadoJogo.getInstancia().getCartaAtual().getOpcoes().get(indice);
        armaSelecionada = null;
        atualizarSelecaoVisual();
    }

    @FXML
    private void selecionarArma1() {
        selecionarArmaIndice(0);
    }

    @FXML
    private void selecionarArma2() {
        selecionarArmaIndice(1);
    }

    @FXML
    private void selecionarArma3() {
        selecionarArmaIndice(2);
    }

    private void selecionarArmaIndice(int indice) {
        armaSelecionada = RepositorioJogo.getArmas().get(indice);
        cenarioSelecionado = null;
        atualizarSelecaoVisual();
    }

    private void atualizarSelecaoVisual() {
        EstadoJogo estado = EstadoJogo.getInstancia();
        List<OpcaoDecoracao> opcoes = estado.getCartaAtual().getOpcoes();
        List<Arma> armas = RepositorioJogo.getArmas();

        String estiloCardNormal = "-fx-background-color: #ffffff; -fx-border-color: #ccbba4; -fx-border-width: 1.5; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 8; -fx-cursor: hand;";
        String estiloCardSel = "-fx-background-color: #fff3dc; -fx-border-color: #b86b14; -fx-border-width: 3; -fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 8; -fx-cursor: hand;";

        cardCenario1.setStyle(cenarioSelecionado == opcoes.get(0) ? estiloCardSel : estiloCardNormal);
        cardCenario2.setStyle(cenarioSelecionado == opcoes.get(1) ? estiloCardSel : estiloCardNormal);
        cardCenario3.setStyle(cenarioSelecionado == opcoes.get(2) ? estiloCardSel : estiloCardNormal);

        cardArma1.setStyle(armaSelecionada == armas.get(0) ? estiloCardSel : estiloCardNormal);
        cardArma2.setStyle(armaSelecionada == armas.get(1) ? estiloCardSel : estiloCardNormal);
        cardArma3.setStyle(armaSelecionada == armas.get(2) ? estiloCardSel : estiloCardNormal);

        double preco = 0;
        if (cenarioSelecionado != null) {
            preco = cenarioSelecionado.getCusto();
            lblSelecaoAtual.setText("Selecionado: " + cenarioSelecionado.getTitulo() + " (" + App.formatarDinheiro(preco) + ")");
        } else if (armaSelecionada != null) {
            preco = armaSelecionada.getPreco();
            lblSelecaoAtual.setText("Selecionado: Arma " + armaSelecionada.getNome() + " (" + App.formatarDinheiro(preco) + ")");
        } else {
            lblSelecaoAtual.setText("Nenhum item selecionado");
        }

        if (cenarioSelecionado == null && armaSelecionada == null) {
            btnFinalizarCompra.setDisable(true);
        } else if (estado.getSaldo() < preco) {
            btnFinalizarCompra.setDisable(true);
            lblSelecaoAtual.setText(lblSelecaoAtual.getText() + " — Saldo insuficiente!");
        } else {
            btnFinalizarCompra.setDisable(false);
        }
    }

    @FXML
    private void acaoFinalizarCompra() {
        EstadoJogo estado = EstadoJogo.getInstancia();

        if (cenarioSelecionado == null && armaSelecionada == null) {
            App.mostrarAlerta(Alert.AlertType.WARNING, "Atenção", "Selecione um cenário ou uma arma antes de finalizar.");
            return;
        }

        if (cenarioSelecionado != null) {
            if (estado.getSaldo() < cenarioSelecionado.getCusto()) {
                App.mostrarAlerta(Alert.AlertType.WARNING, "Saldo Insuficiente",
                        "Você não possui dinheiro suficiente para esta decoração.");
                return;
            }
            OpcaoDecoracao escolhida = cenarioSelecionado;
            Jornal novoJornal = estado.concluirCasamentoComDecoracao(escolhida);

            String resultadoMsg;
            if ("CORRETO".equals(escolhida.getNivelAcerto())) {
                resultadoMsg = "Decoração PERFEITA! Os noivos aprovaram todos os detalhes.";
            } else if ("PARCIAL".equals(escolhida.getNivelAcerto())) {
                resultadoMsg = "Decoração PARCIALMENTE correta. Os noivos ficaram razoavelmente satisfeitos.";
            } else {
                resultadoMsg = "Decoração INCORRETA! Os noivos reclamaram bastante e pagaram menos.";
            }

            resultadoMsg += "\n\nPagamento recebido: " + App.formatarDinheiro(escolhida.getRecompensa())
                    + "\nNovo saldo: " + App.formatarDinheiro(estado.getSaldo());

            if (novoJornal != null) {
                resultadoMsg += "\n\nPista obtida: Jornal " + novoJornal.getNumero() + " arquivado na Prancheta!";
            }

            cenarioSelecionado = null;
            App.mostrarAlerta(Alert.AlertType.INFORMATION, "Casamento Concluído", resultadoMsg);
            acaoFecharTelefone();
            return;
        }

        if (armaSelecionada != null) {
            if (estado.getSaldo() < armaSelecionada.getPreco()) {
                App.mostrarAlerta(Alert.AlertType.WARNING, "Saldo Insuficiente",
                        "Você não possui dinheiro suficiente para comprar esta arma.");
                return;
            }
            estado.comprarArma(armaSelecionada);
            App.mostrarAlerta(Alert.AlertType.INFORMATION, "Arma Adquirida",
                    "Você comprou a arma: " + armaSelecionada.getNome() + "!\nEla já está equipada no seu Inventário.");
            armaSelecionada = null;
            carregarDadosLoja();
        }
    }

    @FXML
    private void acaoFecharTelefone() {
        if (onFechar != null) {
            onFechar.run();
        }
    }
}
