-- =====================================================================
-- Script SQL do Banco de Dados - A Maldição das Núpcias
-- Ferramenta: PostgreSQL / pgAdmin
-- =====================================================================
-- 1. Crie o banco de dados no pgAdmin (ou execute a linha abaixo separada):
--    CREATE DATABASE maldicao_nupcias;
-- 2. Depois, abra o Query Tool DENTRO do banco "maldicao_nupcias" e execute
--    todo o restante deste script.
-- =====================================================================

CREATE TABLE IF NOT EXISTS jogador (
    id_jogador SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL UNIQUE,
    data_cadastro TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS partida (
    id_partida SERIAL PRIMARY KEY,
    id_jogador INT NOT NULL REFERENCES jogador(id_jogador) ON DELETE CASCADE,
    pontuacao INT NOT NULL DEFAULT 0,
    dinheiro_final NUMERIC(12, 2) NOT NULL DEFAULT 0,
    casamentos_concluidos INT NOT NULL DEFAULT 0,
    jornais_coletados INT NOT NULL DEFAULT 0,
    arma_usada VARCHAR(50),
    venceu BOOLEAN NOT NULL DEFAULT FALSE,
    data_partida TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS ranking (
    id_ranking SERIAL PRIMARY KEY,
    id_jogador INT NOT NULL UNIQUE REFERENCES jogador(id_jogador) ON DELETE CASCADE,
    melhor_pontuacao INT NOT NULL DEFAULT 0,
    total_vitorias INT NOT NULL DEFAULT 0,
    total_partidas INT NOT NULL DEFAULT 0,
    atualizado_em TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);
