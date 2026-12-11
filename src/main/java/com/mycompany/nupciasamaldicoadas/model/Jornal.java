package com.mycompany.nupciasamaldicoadas.model;

public class Jornal {
    private int numero;
    private String titulo;
    private String conteudo;
    private String fraseLatim;
    private String palavraChave;
    private boolean verdadeiro;

    public Jornal(int numero, String titulo, String conteudo, String fraseLatim, String palavraChave, boolean verdadeiro) {
        this.numero = numero;
        this.titulo = titulo;
        this.conteudo = conteudo;
        this.fraseLatim = fraseLatim;
        this.palavraChave = palavraChave;
        this.verdadeiro = verdadeiro;
    }

    public int getNumero() { return numero; }
    public String getTitulo() { return titulo; }
    public String getConteudo() { return conteudo; }
    public String getFraseLatim() { return fraseLatim; }
    public String getPalavraChave() { return palavraChave; }
    public boolean isVerdadeiro() { return verdadeiro; }
}
