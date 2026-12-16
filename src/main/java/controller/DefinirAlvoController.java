package controller;

import com.mycompany.maldicaonupcia.App;
import dao.PartidaDAO;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import model.Arma;
import model.EstadoJogo;
import model.Jornal;
import model.Partida;
import model.RepositorioJogo;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * Controlador da tela Boss / Finalizacao (Definir Alvo).
 */
public class DefinirAlvoController {

    @FXML
    private ImageView imgFundo;
    @FXML
    private VBox painelEscolha;
    @FXML
    private VBox painelVitoria;

    @FXML
    private CheckBox chkJornal1;
    @FXML
    private CheckBox chkJornal2;
    @FXML
    private CheckBox chkJornal3;
    @FXML
    private CheckBox chkJornal4;
    @FXML
    private CheckBox chkJornal5;

    @FXML
    private ChoiceBox<String> cbSuspeitos;
    @FXML
    private ImageView imgArmaEquipada;
    @FXML
    private Label lblArmaEquipada;
    @FXML
    private Label lblSaldoAtual;
    @FXML
    private Label lblResumoVitoria;

    @FXML
    public void initialize() {
        imgFundo.setImage(App.carregarImagem("/cenario/Igr.Frente.jpg"));

        List<Jornal> jornais = RepositorioJogo.getJornais();
        chkJornal1.setText(jornais.get(0).getTituloCheckBox());
        chkJornal2.setText(jornais.get(1).getTituloCheckBox());
        chkJornal3.setText(jornais.get(2).getTituloCheckBox());
        chkJornal4.setText(jornais.get(3).getTituloCheckBox());
        chkJornal5.setText(jornais.get(4).getTituloCheckBox());

        cbSuspeitos.getItems().addAll("Padre", "Avô", "Policial");

        atualizarStatus();
    }

    private void atualizarStatus() {
        EstadoJogo estado = EstadoJogo.getInstancia();
        Arma arma = estado.getArmaEquipada();
        if (arma != null) {
            imgArmaEquipada.setImage(App.carregarImagem(arma.getCaminhoImagem()));
            lblArmaEquipada.setText(arma.getNome());
        } else {
            imgArmaEquipada.setImage(null);
            lblArmaEquipada.setText("Nenhuma");
        }
        lblSaldoAtual.setText("Saldo: " + App.formatarDinheiro(estado.getSaldo()));
    }

    @FXML
    private void acaoDerrotarAlvo() {
        String suspeito = cbSuspeitos.getValue();
        if (suspeito == null || suspeito.isEmpty()) {
            App.mostrarAlerta(Alert.AlertType.WARNING, "Selecione um Suspeito",
                    "Escolha um suspeito na lista (ChoiceBox) antes de atacar.");
            return;
        }

        EstadoJogo estado = EstadoJogo.getInstancia();
        Arma arma = estado.getArmaEquipada();

        // Jornais verdadeiros: 1, 4 e 5
        boolean jornaisCorretos = chkJornal1.isSelected()
                && !chkJornal2.isSelected()
                && !chkJornal3.isSelected()
                && chkJornal4.isSelected()
                && chkJornal5.isSelected();

        boolean suspeitoCorreto = "Padre".equals(suspeito);
        boolean armaCorreta = arma != null && "Cruz".equalsIgnoreCase(arma.getNome());

        if (!jornaisCorretos && !suspeitoCorreto) {
            estado.aplicarPenalidadeErroAlvo(0.25);
            App.mostrarAlerta(Alert.AlertType.ERROR, "Falha Total (Perdeu Arma e 25% do saldo)",
                    "eu não to entendendo nada do que eu to fazendo. Nada faz sentido, "
                            + "preciso analisar melhor os dados coletados e tentar compreender quem é o culpado da história.");
            voltarParaGameplay();
            return;
        }

        if (!jornaisCorretos) {
            estado.aplicarPenalidadeErroAlvo(0.15);
            App.mostrarAlerta(Alert.AlertType.WARNING, "Jornais Incorretos (Perdeu Arma e 15% do saldo)",
                    "hmm, não é possível que esses jornais contenham informações corretas. "
                            + "Preciso analisar melhor os JORNAIS.");
            voltarParaGameplay();
            return;
        }

        if (!suspeitoCorreto) {
            estado.aplicarPenalidadeErroAlvo(0.15);
            App.mostrarAlerta(Alert.AlertType.WARNING, "Suspeito Incorreto (Perdeu Arma e 15% do saldo)",
                    "consegui coletar todos os dados necessários dos Jornais, mas ainda estou confuso em acusar algum Suspeito. "
                            + "Devo pensar melhor em quem é o SUSPEITO.");
            voltarParaGameplay();
            return;
        }

        if (!armaCorreta) {
            estado.aplicarPenalidadeErroAlvo(0.0);
            App.mostrarAlerta(Alert.AlertType.WARNING, "Arma Incorreta",
                    "é ele! Eu sei que é ele! todas as pistas levam para ele. "
                            + "Preciso encontrar uma ARMA capaz de derrotá-lo.");
            voltarParaGameplay();
            return;
        }

        // Vitoria!
        estado.registrarVitoria();
        salvarVitoriaNoBanco(estado);
        App.fecharInventario();

        painelEscolha.setVisible(false);
        painelEscolha.setManaged(false);
        painelVitoria.setVisible(true);
        painelVitoria.setManaged(true);

        lblResumoVitoria.setText("Detetive: " + estado.getJogadorAtual().getNome()
                + "\nPontuação Final: " + estado.getPontuacao()
                + "\nSaldo Restante: " + App.formatarDinheiro(estado.getSaldo())
                + "\nCasamentos Preparados: " + estado.getCasamentosConcluidos());
    }

    private void salvarVitoriaNoBanco(EstadoJogo estado) {
        if (!estado.isBancoDisponivel() || estado.getJogadorAtual().getId() <= 0) {
            return;
        }
        Partida partida = new Partida();
        partida.setIdJogador(estado.getJogadorAtual().getId());
        partida.setPontuacao(estado.getPontuacao());
        partida.setDinheiroFinal(estado.getSaldo());
        partida.setCasamentosConcluidos(estado.getCasamentosConcluidos());
        partida.setJornaisColetados(estado.getJornaisColetados().size());
        partida.setArmaUsada(estado.getArmaEquipada() != null ? estado.getArmaEquipada().getNome() : "Cruz");
        partida.setVenceu(true);
        try {
            new PartidaDAO().registrarPartida(partida);
        } catch (SQLException e) {
            App.mostrarAlerta(Alert.AlertType.WARNING, "Aviso do Banco",
                    "Vitória concluída, mas não foi possível salvar no PostgreSQL: " + e.getMessage());
        }
    }

    @FXML
    private void acaoVoltar() {
        voltarParaGameplay();
    }

    private void voltarParaGameplay() {
        try {
            App.setRoot("Gameplay");
        } catch (IOException e) {
            App.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível retornar à Gameplay: " + e.getMessage());
        }
    }

    @FXML
    private void acaoIrRanking() {
        try {
            App.setRoot("Ranking");
        } catch (IOException e) {
            App.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível abrir o Ranking: " + e.getMessage());
        }
    }

    @FXML
    private void acaoIrMenu() {
        try {
            App.setRoot("MenuPrincipal");
        } catch (IOException e) {
            App.mostrarAlerta(Alert.AlertType.ERROR, "Erro", "Não foi possível voltar ao Menu: " + e.getMessage());
        }
    }
}
