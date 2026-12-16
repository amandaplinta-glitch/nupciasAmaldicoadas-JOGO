package model;

/**
 * Representa um jogador cadastrado no banco de dados.
 */
public class Jogador {

    private int id;
    private String nome;

    public Jogador() {
    }

    public Jogador(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
