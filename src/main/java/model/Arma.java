package model;

/**
 * Representa uma arma disponivel na loja Wedding TLP.
 */
public class Arma {

    private final String nome;
    private final String caminhoImagem;
    private final double preco;
    private final String descricao;

    public Arma(String nome, String caminhoImagem, double preco, String descricao) {
        this.nome = nome;
        this.caminhoImagem = caminhoImagem;
        this.preco = preco;
        this.descricao = descricao;
    }

    public String getNome() {
        return nome;
    }

    public String getCaminhoImagem() {
        return caminhoImagem;
    }

    public double getPreco() {
        return preco;
    }

    public String getDescricao() {
        return descricao;
    }
}
