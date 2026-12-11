package com.mycompany.nupciasamaldicoadas.dao;

import com.mycompany.nupciasamaldicoadas.model.Jogador;
import com.mycompany.nupciasamaldicoadas.model.RankingItem;
import com.mycompany.nupciasamaldicoadas.util.ConexaoDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RankingDAO {

    public void registrarPontuacao(Jogador j) throws SQLException {
        String sql = "INSERT INTO ranking (jogador_id, nome_jogador, pontuacao_final, casamentos_concluidos) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, j.getId());
            stmt.setString(2, j.getNome());
            stmt.setInt(3, j.getPontuacao());
            stmt.setInt(4, j.getDiaAtual() - 1);
            stmt.executeUpdate();
        }
    }

    public List<RankingItem> listarTopRanking() throws SQLException {
        List<RankingItem> lista = new ArrayList<>();
        String sql = "SELECT nome_jogador, pontuacao_final, casamentos_concluidos FROM ranking ORDER BY pontuacao_final DESC LIMIT 20";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            int pos = 1;
            while (rs.next()) {
                lista.add(new RankingItem(
                    pos++,
                    rs.getString("nome_jogador"),
                    rs.getInt("pontuacao_final"),
                    rs.getInt("casamentos_concluidos")
                ));
            }
        }
        return lista;
    }
}
