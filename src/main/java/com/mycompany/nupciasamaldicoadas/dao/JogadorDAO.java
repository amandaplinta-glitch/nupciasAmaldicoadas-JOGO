package com.mycompany.nupciasamaldicoadas.dao;

import com.mycompany.nupciasamaldicoadas.model.Jogador;
import com.mycompany.nupciasamaldicoadas.util.ConexaoDB;
import java.sql.*;

public class JogadorDAO {

    public Jogador buscarOuCriar(String nome) throws SQLException {
        String sqlBusca = "SELECT j.*, u.nivel_carisma, u.nivel_olho_clinico, u.nivel_bom_gosto " +
                          "FROM jogadores j LEFT JOIN upgrades u ON j.id = u.jogador_id WHERE j.nome = ?";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sqlBusca)) {
            stmt.setString(1, nome);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Jogador j = new Jogador();
                j.setId(rs.getInt("id"));
                j.setNome(rs.getString("nome"));
                j.setSaldo(rs.getDouble("saldo"));
                j.setPontuacao(rs.getInt("pontuacao"));
                j.setDiaAtual(rs.getInt("dia_atual"));
                j.setTemArma(rs.getBoolean("tem_arma"));
                j.setNivelCarisma(rs.getInt("nivel_carisma"));
                j.setNivelOlhoClinico(rs.getInt("nivel_olho_clinico"));
                j.setNivelBomGosto(rs.getInt("nivel_bom_gosto"));
                return j;
            }
        }

        // Se não existir, cria novo jogador e registro de upgrades
        String sqlInsert = "INSERT INTO jogadores (nome) VALUES (?) RETURNING id";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sqlInsert)) {
            stmt.setString(1, nome);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                int novoId = rs.getInt(1);
                try (PreparedStatement stmtUpg = conn.prepareStatement("INSERT INTO upgrades (jogador_id) VALUES (?)")) {
                    stmtUpg.setInt(1, novoId);
                    stmtUpg.executeUpdate();
                }
                Jogador novo = new Jogador(nome);
                novo.setId(novoId);
                return novo;
            }
        }
        return null;
    }

    public void atualizarProgresso(Jogador j) throws SQLException {
        String sql = "UPDATE jogadores SET saldo = ?, pontuacao = ?, dia_atual = ?, tem_arma = ? WHERE id = ?";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDouble(1, j.getSaldo());
            stmt.setInt(2, j.getPontuacao());
            stmt.setInt(3, j.getDiaAtual());
            stmt.setBoolean(4, j.isTemArma());
            stmt.setInt(5, j.getId());
            stmt.executeUpdate();
        }

        String sqlUpg = "UPDATE upgrades SET nivel_carisma = ?, nivel_olho_clinico = ?, nivel_bom_gosto = ? WHERE jogador_id = ?";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sqlUpg)) {
            stmt.setInt(1, j.getNivelCarisma());
            stmt.setInt(2, j.getNivelOlhoClinico());
            stmt.setInt(3, j.getNivelBomGosto());
            stmt.setInt(4, j.getId());
            stmt.executeUpdate();
        }
    }
}
