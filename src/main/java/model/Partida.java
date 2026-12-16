package model;

/**
 * Representa o historico de uma partida concluida.
 */
public class Partida {

    private int id;
    private int idJogador;
    private String nomeJogador;
    private int pontuacao;
    private double dinheiroFinal;
    private int casamentosConcluidos;
    private int jornaisColetados;
    private String armaUsada;
    private boolean venceu;
    private String dataPartida;

    public Partida() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdJogador() {
        return idJogador;
    }

    public void setIdJogador(int idJogador) {
        this.idJogador = idJogador;
    }

    public String getNomeJogador() {
        return nomeJogador;
    }

    public void setNomeJogador(String nomeJogador) {
        this.nomeJogador = nomeJogador;
    }

    public int getPontuacao() {
        return pontuacao;
    }

    public void setPontuacao(int pontuacao) {
        this.pontuacao = pontuacao;
    }

    public double getDinheiroFinal() {
        return dinheiroFinal;
    }

    public void setDinheiroFinal(double dinheiroFinal) {
        this.dinheiroFinal = dinheiroFinal;
    }

    public int getCasamentosConcluidos() {
        return casamentosConcluidos;
    }

    public void setCasamentosConcluidos(int casamentosConcluidos) {
        this.casamentosConcluidos = casamentosConcluidos;
    }

    public int getJornaisColetados() {
        return jornaisColetados;
    }

    public void setJornaisColetados(int jornaisColetados) {
        this.jornaisColetados = jornaisColetados;
    }

    public String getArmaUsada() {
        return armaUsada;
    }

    public void setArmaUsada(String armaUsada) {
        this.armaUsada = armaUsada;
    }

    public boolean isVenceu() {
        return venceu;
    }

    public void setVenceu(boolean venceu) {
        this.venceu = venceu;
    }

    public String getDataPartida() {
        return dataPartida;
    }

    public void setDataPartida(String dataPartida) {
        this.dataPartida = dataPartida;
    }

    public String getStatusTexto() {
        return venceu ? "Vitória" : "Em andamento / Derrota";
    }
}
