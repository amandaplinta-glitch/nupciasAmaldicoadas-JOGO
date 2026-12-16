package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Classe utilitaria responsavel pela conexao JDBC com o PostgreSQL.
 */
public class ConexaoBD {

    private static final String URL = "jdbc:postgresql://localhost:5432/maldicao_nupcias";
    private static final String USUARIO = "postgres";
    private static final String SENHA = "postgresql";

    /**
     * Abre e retorna uma nova conexao com o banco PostgreSQL.
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }

    /**
     * Garante que as tabelas basicas existam no banco configurado.
     */
    public static void inicializarTabelas() throws SQLException {
        String sqlJogador = "CREATE TABLE IF NOT EXISTS jogador ("
                + "id_jogador SERIAL PRIMARY KEY, "
                + "nome VARCHAR(100) NOT NULL UNIQUE, "
                + "data_cadastro TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP"
                + ")";

        String sqlPartida = "CREATE TABLE IF NOT EXISTS partida ("
                + "id_partida SERIAL PRIMARY KEY, "
                + "id_jogador INT NOT NULL REFERENCES jogador(id_jogador) ON DELETE CASCADE, "
                + "pontuacao INT NOT NULL DEFAULT 0, "
                + "dinheiro_final NUMERIC(12, 2) NOT NULL DEFAULT 0, "
                + "casamentos_concluidos INT NOT NULL DEFAULT 0, "
                + "jornais_coletados INT NOT NULL DEFAULT 0, "
                + "arma_usada VARCHAR(50), "
                + "venceu BOOLEAN NOT NULL DEFAULT FALSE, "
                + "data_partida TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP"
                + ")";

        String sqlRanking = "CREATE TABLE IF NOT EXISTS ranking ("
                + "id_ranking SERIAL PRIMARY KEY, "
                + "id_jogador INT NOT NULL UNIQUE REFERENCES jogador(id_jogador) ON DELETE CASCADE, "
                + "melhor_pontuacao INT NOT NULL DEFAULT 0, "
                + "total_vitorias INT NOT NULL DEFAULT 0, "
                + "total_partidas INT NOT NULL DEFAULT 0, "
                + "atualizado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP"
                + ")";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sqlJogador);
            stmt.execute(sqlPartida);
            stmt.execute(sqlRanking);
        }
    }
}
