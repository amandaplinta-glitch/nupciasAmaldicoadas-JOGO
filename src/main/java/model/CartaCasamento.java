package model;

import java.util.List;

/**
 * Representa uma carta de pedido de casamento com suas 3 opcoes de cenario.
 */
public class CartaCasamento {

    private final int numero;
    private final String titulo;
    private final String texto;
    private final List<OpcaoDecoracao> opcoes;

    public CartaCasamento(int numero, String titulo, String texto, List<OpcaoDecoracao> opcoes) {
        this.numero = numero;
        this.titulo = titulo;
        this.texto = texto;
        this.opcoes = opcoes;
    }

    public int getNumero() {
        return numero;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getTexto() {
        return texto;
    }

    public List<OpcaoDecoracao> getOpcoes() {
        return opcoes;
    }
}
