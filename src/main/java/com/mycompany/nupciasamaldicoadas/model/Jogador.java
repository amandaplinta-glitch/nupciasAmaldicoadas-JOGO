package com.mycompany.nupciasamaldicoadas.model;

public class Jogador {
    private int id;
    private String nome;
    private double saldo;
    private int pontuacao;
    private int diaAtual;
    private boolean temArma;
    
    // Upgrades persistentes
    private int nivelCarisma;
    private int nivelOlhoClinico;
    private int nivelBomGosto;

    public Jogador() {}

    public Jogador(String nome) {
        this.nome = nome;
        this.saldo = 100.0;
        this.pontuacao = 0;
        this.diaAtual = 1;
        this.temArma = false;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }

    public int getPontuacao() { return pontuacao; }
    public void setPontuacao(int pontuacao) { this.pontuacao = pontuacao; }

    public int getDiaAtual() { return diaAtual; }
    public void setDiaAtual(int diaAtual) { this.diaAtual = diaAtual; }

    public boolean isTemArma() { return temArma; }
    public void setTemArma(boolean temArma) { this.temArma = temArma; }

    public int getNivelCarisma() { return nivelCarisma; }
    public void setNivelCarisma(int nivelCarisma) { this.nivelCarisma = nivelCarisma; }

    public int getNivelOlhoClinico() { return nivelOlhoClinico; }
    public void setNivelOlhoClinico(int nivelOlhoClinico) { this.nivelOlhoClinico = nivelOlhoClinico; }

    public int getNivelBomGosto() { return nivelBomGosto; }
    public void setNivelBomGosto(int nivelBomGosto) { this.nivelBomGosto = nivelBomGosto; }
}
