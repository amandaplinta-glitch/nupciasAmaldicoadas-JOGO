package model;

/**
 * Representa uma das 3 opcoes de decoracao para um casamento.
 */
public class OpcaoDecoracao {

    private final String titulo;
    private final String caminhoImagem;
    private final String nivelAcerto; // "CORRETO", "PARCIAL", "INCORRETO"
    private final double custo;
    private final double recompensa;

    public OpcaoDecoracao(String titulo, String caminhoImagem, String nivelAcerto, double custo, double recompensa) {
        this.titulo = titulo;
        this.caminhoImagem = caminhoImagem;
        this.nivelAcerto = nivelAcerto;
        this.custo = custo;
        this.recompensa = recompensa;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getCaminhoImagem() {
        return caminhoImagem;
    }

    public String getNivelAcerto() {
        return nivelAcerto;
    }

    public double getCusto() {
        return custo;
    }

    public double getRecompensa() {
        return recompensa;
    }

    public boolean geraJornal() {
        return "CORRETO".equals(nivelAcerto) || "PARCIAL".equals(nivelAcerto);
    }
}
