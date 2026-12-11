package com.mycompany.nupciasamaldicoadas.model;

public class RankingItem {
    private int posicao;
    private String nomeJogador;
    private int pontuacao;
    private int casamentos;

    public RankingItem(int posicao, String nomeJogador, int pontuacao, int casamentos) {
        this.posicao = posicao;
        this.nomeJogador = nomeJogador;
        this.pontuacao = pontuacao;
        this.casamentos = casamentos;
    }

    public int getPosicao() { return posicao; }
    public String getNomeJogador() { return nomeJogador; }
    public int getPontuacao() { return pontuacao; }
    public int getCasamentos() { return casamentos; }
}
