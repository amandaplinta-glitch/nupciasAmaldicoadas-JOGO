package controller;

import com.mycompany.maldicaonupcia.App;
import dao.PartidaDAO;
import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import model.EstadoJogo;
import model.Jornal;
import model.Partida;
import model.RepositorioJogo;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * Controlador principal da tela de Gameplay (Frente, Interior e Jardim).
 */
public class GameplayController {

    @FXML
    private ImageView imgCenario;
    @FXML
    private Label lblJogador;
    @FXML
    private Label lblArea;
    @FXML
    private Label lblDia;
    @FXML
    private Label lblSaldo;
    @FXML
    private Label lblJornais;
    @FXML
    private Label lblArma;
    @FXML
    private Label lblNotificacao;

    @FXML
    private Button btnPrepararCasamento;
    @FXML
    private Button btnInspecionarJardim;
    @FXML
    private Button btnDefinirAlvo;

    @FXML
    private VBox boxNarrativa;
    @FXML
    private Label lblTextoNarrativa;
    @FXML
    private Button btnProximoNarrativa;

    private int indiceNarrativa = 0;
    private int jornaisNotificados = 0;
    private PauseTransition timerNotificacao;

    @FXML
    public void initialize() {
        EstadoJogo estado = EstadoJogo.getInstancia();
        jornaisNotificados = estado.getJornaisColetados().size();
        estado.setListenerGameplay(this::atualizarInterface);

        if (!estado.isIntroducaoExibida()) {
            indiceNarrativa = 0;
            exibirNarrativaAtual();
        }
        atualizarInterface();
    }

    private void exibirNarrativaAtual() {
        List<String> textos = RepositorioJogo.getTextosIntro();
        if (indiceNarrativa < textos.size()) {
            boxNarrativa.setVisible(true);
            boxNarrativa.setManaged(true);
            lblTextoNarrativa.setText(textos.get(indiceNarrativa));
        } else {
            boxNarrativa.setVisible(false);
            boxNarrativa.setManaged(false);
            EstadoJogo.getInstancia().setIntroducaoExibida(true);
        }
    }

    @FXML
    private void acaoProximoNarrativa() {
        indiceNarrativa++;
        exibirNarrativaAtual();
        atualizarInterface();
    }

    private void atualizarInterface() {
        EstadoJogo estado = EstadoJogo.getInstancia();

        lblJogador.setText("Detetive: " + estado.getJogadorAtual().getNome());
        lblDia.setText("Dia: " + estado.getDiaAtual());
        lblSaldo.setText("Saldo: " + App.formatarDinheiro(estado.getSaldo()));
        lblJornais.setText("Jornais: " + estado.getJornaisColetados().size() + "/5");
        lblArma.setText("Arma: " + (estado.getArmaEquipada() != null ? estado.getArmaEquipada().getNome() : "Nenhuma"));

        String area = estado.getAreaAtual();
        if ("INTERIOR".equals(area)) {
            if (estado.getUltimaDecoracaoComprada() != null && !estado.isCasamentoEmPreparacao()) {
                imgCenario.setImage(App.carregarImagem(estado.getUltimaDecoracaoComprada().getCaminhoImagem()));
            } else {
                imgCenario.setImage(App.carregarImagem("/cenario/Igr.Interior.png"));
            }
        } else if ("JARDIM".equals(area)) {
            imgCenario.setImage(App.carregarImagem("/cenario/Jardim.jpg"));
        } else {
            imgCenario.setImage(App.carregarImagem("/cenario/Igr.Frente.jpg"));
        }

        boolean podeInteragir = estado.isIntroducaoExibida();
        boolean noInterior = "INTERIOR".equals(area) && podeInteragir;
        boolean noJardim = "JARDIM".equals(area) && podeInteragir;
        boolean naFrenteEPronto = "FRENTE".equals(area) && podeInteragir && estado.podeDefinirAlvo();

        btnPrepararCasamento.setVisible(noInterior);
        btnPrepararCasamento.setManaged(noInterior);
        btnPrepararCasamento.setText(estado.isCasamentoEmPreparacao()
                ? "Casamento em Preparação (Veja o Envelope!)"
                : "Preparar Casamento");
        btnPrepararCasamento.setDisable(estado.isCasamentoEmPreparacao());

        btnInspecionarJardim.setVisible(noJardim);
        btnInspecionarJardim.setManaged(noJardim);

        btnDefinirAlvo.setVisible(naFrenteEPronto);
        btnDefinirAlvo.setManaged(naFrenteEPronto);

        verificarNotificacaoJornal(estado);
    }

    private void verificarNotificacaoJornal(EstadoJogo estado) {
        int qtdAtual = estado.getJornaisColetados().size();
        if (qtdAtual > jornaisNotificados) {
            jornaisNotificados = qtdAtual;
            if (estado.todosJornaisColetados()) {
                mostrarNotificacaoTemporaria(
                        "Todas as pistas foram coletadas, agora eu preciso analisar quais pistas são verdadeiras "
                                + "e quais são incoerentes; E depois comprar uma arma para derrotar o assassino.",
                        8
                );
            } else {
                Jornal ultimo = estado.getJornaisColetados().get(qtdAtual - 1);
                mostrarNotificacaoTemporaria(
                        "Novo recorte encontrado e salvo na Prancheta! (Jornal " + ultimo.getNumero() + "/5: "
                                + ultimo.getVeiculoEData() + ")",
                        6
                );
            }
        }
    }

    public void mostrarNotificacaoTemporaria(String texto, int segundos) {
        if (timerNotificacao != null) {
            timerNotificacao.stop();
        }
        lblNotificacao.setText(texto);
        lblNotificacao.setVisible(true);
        lblNotificacao.setManaged(true);

        timerNotificacao = new PauseTransition(Duration.seconds(segundos));
        timerNotificacao.setOnFinished(e -> {
            lblNotificacao.setVisible(false);
            lblNotificacao.setManaged(false);
        });
        timerNotificacao.play();
    }

    @FXML
    private void acaoIrFrente() {
        EstadoJogo.getInstancia().setAreaAtual("FRENTE");
    }

    @FXML
    private void acaoIrInterior() {
        EstadoJogo.getInstancia().setAreaAtual("INTERIOR");
    }

    @FXML
    private void acaoIrJardim() {
        EstadoJogo.getInstancia().setAreaAtual("JARDIM");
    }

    @FXML
    private void acaoPrepararCasamento() {
        EstadoJogo estado = EstadoJogo.getInstancia();
        if (!estado.isCasamentoEmPreparacao()) {
            estado.iniciarPreparacaoCasamento();
            App.abrirInventario();
            mostrarNotificacaoTemporaria(
                    "Carta do Dia " + estado.getDiaAtual() + " recebida! Abra o Envelope no Inventário e compre a decoração pelo Telefone.",
                    6
            );
        }
    }

    @FXML
    private void acaoInspecionarJardim() {
        App.mostrarAlerta(Alert.AlertType.INFORMATION, "Jardim da Igreja",
                "As mesas do jardim permanecem intactas após cada cerimônia... "
                        + "Os noivos sempre saem em paz pelo portão, mas algo os condena antes mesmo do fim da viagem.");
    }

    @FXML
    private void acaoDefinirAlvo() {
        try {
            App.setRoot("DefinirAlvo");
        } catch (IOException e) {
            App.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível abrir Definir Alvo: " + e.getMessage());
        }
    }

    @FXML
    private void acaoAbrirInventario() {
        App.abrirInventario();
    }

    @FXML
    private void acaoVoltarMenu() {
        EstadoJogo estado = EstadoJogo.getInstancia();
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Voltar ao Menu");
        confirm.setHeaderText("Deseja encerrar a investigação atual?");
        confirm.setContentText("Seu progresso atual será registrado no histórico se o banco estiver conectado.");
        Optional<ButtonType> resp = confirm.showAndWait();
        if (resp.isEmpty() || resp.get() != ButtonType.OK) {
            return;
        }

        if (estado.isBancoDisponivel() && estado.getJogadorAtual().getId() > 0 && estado.getCasamentosConcluidos() > 0) {
            salvarPartidaAtual(false);
        }

        App.fecharInventario();
        try {
            App.setRoot("MenuPrincipal");
        } catch (IOException e) {
            App.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível voltar ao Menu: " + e.getMessage());
        }
    }

    private void salvarPartidaAtual(boolean venceu) {
        EstadoJogo estado = EstadoJogo.getInstancia();
        Partida partida = new Partida();
        partida.setIdJogador(estado.getJogadorAtual().getId());
        partida.setPontuacao(estado.getPontuacao());
        partida.setDinheiroFinal(estado.getSaldo());
        partida.setCasamentosConcluidos(estado.getCasamentosConcluidos());
        partida.setJornaisColetados(estado.getJornaisColetados().size());
        partida.setArmaUsada(estado.getArmaEquipada() != null ? estado.getArmaEquipada().getNome() : "Nenhuma");
        partida.setVenceu(venceu);
        try {
            new PartidaDAO().registrarPartida(partida);
        } catch (SQLException e) {
            System.err.println("Erro ao salvar partida parcial: " + e.getMessage());
        }
    }
}
