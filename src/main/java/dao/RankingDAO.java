package dao;

import model.RankingEntry;
import util.ConexaoBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RankingDAO {

    public List<RankingEntry> listarRanking() throws SQLException {
        List<RankingEntry> lista = new ArrayList<>();
        String sql = "SELECT j.nome, r.melhor_pontuacao, r.total_vitorias, r.total_partidas "
                + "FROM ranking r "
                + "INNER JOIN jogador j ON j.id_jogador = r.id_jogador "
                + "ORDER BY r.melhor_pontuacao DESC, r.total_vitorias DESC, j.nome ASC";

        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            int pos = 1;
            while (rs.next()) {
                RankingEntry entry = new RankingEntry(
                        pos++,
                        rs.getString("nome"),
                        rs.getInt("melhor_pontuacao"),
                        rs.getInt("total_vitorias"),
                        rs.getInt("total_partidas")
                );
                lista.add(entry);
            }
        }
        return lista;
    }
}
