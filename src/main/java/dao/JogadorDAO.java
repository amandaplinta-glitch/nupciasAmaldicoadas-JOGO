package dao;

import model.Jogador;
import util.ConexaoBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JogadorDAO {

    public Jogador buscarOuCriarPorNome(String nome) throws SQLException {
        String sqlBusca = "SELECT id_jogador, nome FROM jogador WHERE LOWER(nome) = LOWER(?)";
        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sqlBusca)) {
            stmt.setString(1, nome.trim());
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Jogador(rs.getInt("id_jogador"), rs.getString("nome"));
                }
            }
        }

        String sqlInserir = "INSERT INTO jogador (nome) VALUES (?) RETURNING id_jogador";
        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sqlInserir)) {
            stmt.setString(1, nome.trim());
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new Jogador(rs.getInt("id_jogador"), nome.trim());
                }
            }
        }
        throw new SQLException("Nao foi possivel cadastrar o jogador.");
    }
}
