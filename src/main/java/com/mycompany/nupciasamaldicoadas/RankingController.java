package com.mycompany.nupciasamaldicoadas;

import com.mycompany.nupciasamaldicoadas.dao.RankingDAO;
import com.mycompany.nupciasamaldicoadas.model.RankingItem;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.FileChooser;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class RankingController {

    @FXML private TableView<RankingItem> tblRanking;
    @FXML private TableColumn<RankingItem, Integer> colPosicao;
    @FXML private TableColumn<RankingItem, String> colNome;
    @FXML private TableColumn<RankingItem, Integer> colPontuacao;
    @FXML private TableColumn<RankingItem, Integer> colCasamentos;
    @FXML private Label lblStatusExport;

    private List<RankingItem> dadosAtuais;

    @FXML
    public void initialize() {
        colPosicao.setCellValueFactory(new PropertyValueFactory<>("posicao"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nomeJogador"));
        colPontuacao.setCellValueFactory(new PropertyValueFactory<>("pontuacao"));
        colCasamentos.setCellValueFactory(new PropertyValueFactory<>("casamentos"));

        try {
            dadosAtuais = new RankingDAO().listarTopRanking();
            tblRanking.setItems(FXCollections.observableArrayList(dadosAtuais));
        } catch (Exception e) {
            lblStatusExport.setText("Erro ao carregar ranking do PostgreSQL: " + e.getMessage());
        }
    }

    // Requisito Obrigatório: Exportar Ranking em CSV ou TXT
    @FXML
    private void onExportarCSVClick() {
        if (dadosAtuais == null || dadosAtuais.isEmpty()) return;
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Exportar Ranking");
        fileChooser.setInitialFileName("ranking_jogo_tlp2.csv");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Arquivo CSV (*.csv)", "*.csv"));
        File file = fileChooser.showSaveDialog(tblRanking.getScene().getWindow());

        if (file != null) {
            try (FileWriter writer = new FileWriter(file)) {
                writer.write("Posicao;Jogador;Pontuacao;Casamentos\n");
                for (RankingItem item : dadosAtuais) {
                    writer.write(item.getPosicao() + ";" + item.getNomeJogador() + ";" +
                                 item.getPontuacao() + ";" + item.getCasamentos() + "\n");
                }
                lblStatusExport.setText("Arquivo exportado com sucesso em: " + file.getAbsolutePath());
            } catch (IOException e) {
                lblStatusExport.setText("Erro ao exportar: " + e.getMessage());
            }
        }
    }

    @FXML
    private void onVoltarMenuClick() throws IOException {
        App.setRoot("menu");
    }
}
