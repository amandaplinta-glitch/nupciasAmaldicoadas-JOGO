package dao;

import model.Partida;
import util.ConexaoBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO responsavel pelo registro do historico de partidas e atualizacao do ranking.
 */
public class PartidaDAO {

    /**
     * Salva a partida no banco e atualiza o resumo do jogador na tabela ranking.
     */
    public void registrarPartida(Partida partida) throws SQLException {
        String sqlPartida = "INSERT INTO partida "
                + "(id_jogador, pontuacao, dinheiro_final, casamentos_concluidos, jornais_coletados, arma_usada, venceu) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        String sqlRanking = "INSERT INTO ranking (id_jogador, melhor_pontuacao, total_vitorias, total_partidas) "
                + "VALUES (?, ?, ?, 1) "
                + "ON CONFLICT (id_jogador) DO UPDATE SET "
                + "melhor_pontuacao = GREATEST(ranking.melhor_pontuacao, EXCLUDED.melhor_pontuacao), "
                + "total_vitorias = ranking.total_vitorias + EXCLUDED.total_vitorias, "
                + "total_partidas = ranking.total_partidas + 1, "
                + "atualizado_em = CURRENT_TIMESTAMP";

        try (Connection conn = ConexaoBD.getConnection()) {
            conn.setAutoCommit(false);
            try {
                try (PreparedStatement stmtP = conn.prepareStatement(sqlPartida)) {
                    stmtP.setInt(1, partida.getIdJogador());
                    stmtP.setInt(2, partida.getPontuacao());
                    stmtP.setDouble(3, partida.getDinheiroFinal());
                    stmtP.setInt(4, partida.getCasamentosConcluidos());
                    stmtP.setInt(5, partida.getJornaisColetados());
                    stmtP.setString(6, partida.getArmaUsada());
                    stmtP.setBoolean(7, partida.isVenceu());
                    stmtP.executeUpdate();
                }

                try (PreparedStatement stmtR = conn.prepareStatement(sqlRanking)) {
                    stmtR.setInt(1, partida.getIdJogador());
                    stmtR.setInt(2, partida.getPontuacao());
                    stmtR.setInt(3, partida.isVenceu() ? 1 : 0);
                    stmtR.executeUpdate();
                }

                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    /**
     * Retorna as ultimas partidas registradas no historico.
     */
    public List<Partida> listarHistoricoRecente(int limite) throws SQLException {
        List<Partida> lista = new ArrayList<>();
        String sql = "SELECT p.id_partida, p.id_jogador, j.nome, p.pontuacao, p.dinheiro_final, "
                + "p.casamentos_concluidos, p.jornais_coletados, p.arma_usada, p.venceu, p.data_partida "
                + "FROM partida p "
                + "INNER JOIN jogador j ON j.id_jogador = p.id_jogador "
                + "ORDER BY p.data_partida DESC "
                + "LIMIT ?";

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");

        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, limite);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Partida p = new Partida();
                    p.setId(rs.getInt("id_partida"));
                    p.setIdJogador(rs.getInt("id_jogador"));
                    p.setNomeJogador(rs.getString("nome"));
                    p.setPontuacao(rs.getInt("pontuacao"));
                    p.setDinheiroFinal(rs.getDouble("dinheiro_final"));
                    p.setCasamentosConcluidos(rs.getInt("casamentos_concluidos"));
                    p.setJornaisColetados(rs.getInt("jornais_coletados"));
                    p.setArmaUsada(rs.getString("arma_usada"));
                    p.setVenceu(rs.getBoolean("venceu"));
                    Timestamp ts = rs.getTimestamp("data_partida");
                    p.setDataPartida(ts != null ? sdf.format(ts) : "-");
                    lista.add(p);
                }
            }
        }
        return lista;
    }
}
