package controller;

import com.mycompany.maldicaonupcia.App;
import dao.PartidaDAO;
import dao.RankingDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import model.Partida;
import model.RankingEntry;
import util.ConexaoBD;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.util.List;

/**
 * Controlador da tela de Ranking e exportacao CSV/TXT.
 */
public class RankingController {

    @FXML
    private ImageView imgFundo;

    @FXML
    private TableView<RankingEntry> tblRanking;
    @FXML
    private TableColumn<RankingEntry, Integer> colPosicao;
    @FXML
    private TableColumn<RankingEntry, String> colJogador;
    @FXML
    private TableColumn<RankingEntry, Integer> colMelhorPontuacao;
    @FXML
    private TableColumn<RankingEntry, Integer> colVitorias;
    @FXML
    private TableColumn<RankingEntry, Integer> colPartidas;

    @FXML
    private TableView<Partida> tblHistorico;
    @FXML
    private TableColumn<Partida, String> colHistJogador;
    @FXML
    private TableColumn<Partida, Integer> colHistPontuacao;
    @FXML
    private TableColumn<Partida, Double> colHistDinheiro;
    @FXML
    private TableColumn<Partida, Integer> colHistCasamentos;
    @FXML
    private TableColumn<Partida, String> colHistArma;
    @FXML
    private TableColumn<Partida, String> colHistStatus;
    @FXML
    private TableColumn<Partida, String> colHistData;

    private final RankingDAO rankingDAO = new RankingDAO();
    private final PartidaDAO partidaDAO = new PartidaDAO();

    @FXML
    public void initialize() {
        imgFundo.setImage(App.carregarImagem("/cenario/Igr.Frente.jpg"));

        colPosicao.setCellValueFactory(new PropertyValueFactory<>("posicao"));
        colJogador.setCellValueFactory(new PropertyValueFactory<>("nomeJogador"));
        colMelhorPontuacao.setCellValueFactory(new PropertyValueFactory<>("melhorPontuacao"));
        colVitorias.setCellValueFactory(new PropertyValueFactory<>("totalVitorias"));
        colPartidas.setCellValueFactory(new PropertyValueFactory<>("totalPartidas"));

        colHistJogador.setCellValueFactory(new PropertyValueFactory<>("nomeJogador"));
        colHistPontuacao.setCellValueFactory(new PropertyValueFactory<>("pontuacao"));
        colHistDinheiro.setCellValueFactory(new PropertyValueFactory<>("dinheiroFinal"));
        colHistCasamentos.setCellValueFactory(new PropertyValueFactory<>("casamentosConcluidos"));
        colHistArma.setCellValueFactory(new PropertyValueFactory<>("armaUsada"));
        colHistStatus.setCellValueFactory(new PropertyValueFactory<>("statusTexto"));
        colHistData.setCellValueFactory(new PropertyValueFactory<>("dataPartida"));

        carregarDados();
    }

    private void carregarDados() {
        try {
            ConexaoBD.inicializarTabelas();
            List<RankingEntry> ranking = rankingDAO.listarRanking();
            List<Partida> historico = partidaDAO.listarHistoricoRecente(30);

            tblRanking.setItems(FXCollections.observableArrayList(ranking));
            tblHistorico.setItems(FXCollections.observableArrayList(historico));
        } catch (SQLException e) {
            App.mostrarAlerta(Alert.AlertType.WARNING, "Banco de Dados",
                    "Não foi possível consultar o Ranking no PostgreSQL.\n"
                            + "Verifique se o banco 'maldicao_nupcias' está ativo.\n\nDetalhe: " + e.getMessage());
        }
    }

    @FXML
    private void acaoAtualizar() {
        carregarDados();
    }

    @FXML
    private void acaoExportarTXT() {
        FileChooser chooser = new FileChooser();
        chooser.setTitle("Salvar Ranking em TXT");
        chooser.setInitialFileName("ranking_maldicao_nupcias.txt");
        chooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Arquivo Texto (*.txt)", "*.txt"));
        File arquivo = chooser.showSaveDialog(App.getPrimaryStage());
        if (arquivo == null) {
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(arquivo), StandardCharsets.UTF_8))) {
            bw.write("====================================================================");
            bw.newLine();
            bw.write("           A MALDIÇÃO DAS NÚPCIAS - RANKING OFICIAL");
            bw.newLine();
            bw.write("====================================================================");
            bw.newLine();
            bw.write(String.format("%-4s %-24s %-12s %-10s %-10s", "#", "Jogador", "Pontuação", "Vitórias", "Partidas"));
            bw.newLine();
            bw.write("--------------------------------------------------------------------");
            bw.newLine();
            for (RankingEntry r : tblRanking.getItems()) {
                bw.write(String.format("%-4d %-24s %-12d %-10d %-10d",
                        r.getPosicao(), r.getNomeJogador(), r.getMelhorPontuacao(),
                        r.getTotalVitorias(), r.getTotalPartidas()));
                bw.newLine();
            }
            bw.newLine();
            bw.write("==================== HISTÓRICO RECENTE =============================");
            bw.newLine();
            for (Partida p : tblHistorico.getItems()) {
                bw.write(String.format("%s | Pts: %d | Saldo: %s | Casam.: %d | Arma: %s | %s (%s)",
                        p.getNomeJogador(), p.getPontuacao(), App.formatarDinheiro(p.getDinheiroFinal()),
                        p.getCasamentosConcluidos(), p.getArmaUsada(), p.getStatusTexto(), p.getDataPartida()));
                bw.newLine();
            }
            App.mostrarAlerta(Alert.AlertType.INFORMATION, "Exportação Concluída",
                    "Ranking exportado com sucesso para:\n" + arquivo.getAbsolutePath());
        } catch (IOException e) {
            App.mostrarAlerta(Alert.AlertType.ERROR, "Erro ao Exportar",
                    "Não foi possível salvar o arquivo TXT: " + e.getMessage());
        }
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
