package model;

/**
 * Linha de exibicao para a tabela de Ranking.
 */
public class RankingEntry {

    private int posicao;
    private String nomeJogador;
    private int melhorPontuacao;
    private int totalVitorias;
    private int totalPartidas;

    public RankingEntry() {
    }

    public RankingEntry(int posicao, String nomeJogador, int melhorPontuacao, int totalVitorias, int totalPartidas) {
        this.posicao = posicao;
        this.nomeJogador = nomeJogador;
        this.melhorPontuacao = melhorPontuacao;
        this.totalVitorias = totalVitorias;
        this.totalPartidas = totalPartidas;
    }

    public int getPosicao() {
        return posicao;
    }

    public void setPosicao(int posicao) {
        this.posicao = posicao;
    }

    public String getNomeJogador() {
        return nomeJogador;
    }

    public void setNomeJogador(String nomeJogador) {
        this.nomeJogador = nomeJogador;
    }

    public int getMelhorPontuacao() {
        return melhorPontuacao;
    }

    public void setMelhorPontuacao(int melhorPontuacao) {
        this.melhorPontuacao = melhorPontuacao;
    }

    public int getTotalVitorias() {
        return totalVitorias;
    }

    public void setTotalVitorias(int totalVitorias) {
        this.totalVitorias = totalVitorias;
    }

    public int getTotalPartidas() {
        return totalPartidas;
    }

    public void setTotalPartidas(int totalPartidas) {
        this.totalPartidas = totalPartidas;
    }
}
