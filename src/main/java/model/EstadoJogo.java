package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Gerencia o estado atual da run (sessao ativa do jogador).
 */
public class EstadoJogo {

    private static final EstadoJogo INSTANCIA = new EstadoJogo();

    public static final double SALDO_INICIAL = 10000.0;

    private Jogador jogadorAtual;
    private double saldo;
    private int pontuacao;
    private int diaAtual;
    private int casamentosConcluidos;
    private boolean introducaoExibida;
    private boolean casamentoEmPreparacao;
    private OpcaoDecoracao ultimaDecoracaoComprada;
    private Arma armaEquipada;
    private final List<Jornal> jornaisColetados = new ArrayList<>();
    private String areaAtual; // "FRENTE", "INTERIOR", "JARDIM"
    private boolean partidaFinalizada;
    private boolean bancoDisponivel;

    private Runnable listenerGameplay;
    private Runnable listenerInventario;

    private EstadoJogo() {
        reiniciarPartida(new Jogador(0, "Detetive"));
    }

    public static EstadoJogo getInstancia() {
        return INSTANCIA;
    }

    /**
     * Reinicia todos os dados da run para um novo jogo.
     */
    public void reiniciarPartida(Jogador jogador) {
        this.jogadorAtual = jogador;
        this.saldo = SALDO_INICIAL;
        this.pontuacao = 0;
        this.diaAtual = 1;
        this.casamentosConcluidos = 0;
        this.introducaoExibida = false;
        this.casamentoEmPreparacao = false;
        this.ultimaDecoracaoComprada = null;
        this.armaEquipada = null;
        this.jornaisColetados.clear();
        this.areaAtual = "FRENTE";
        this.partidaFinalizada = false;
        notificarMudancas();
    }

    public CartaCasamento getCartaAtual() {
        return RepositorioJogo.getCartaDoDia(diaAtual);
    }

    public void iniciarPreparacaoCasamento() {
        garantirSaldoMinimoParaCasamento();
        this.casamentoEmPreparacao = true;
        this.ultimaDecoracaoComprada = null;
        notificarMudancas();
    }

    /**
     * Garante que o jogador nunca fique travado sem poder pagar nenhuma decoracao.
     */
    private void garantirSaldoMinimoParaCasamento() {
        double menorCusto = Double.MAX_VALUE;
        for (OpcaoDecoracao op : getCartaAtual().getOpcoes()) {
            if (op.getCusto() < menorCusto) {
                menorCusto = op.getCusto();
            }
        }
        if (saldo < menorCusto) {
            saldo = menorCusto;
        }
    }

    /**
     * Processa a compra de uma decoracao e conclui o casamento do dia.
     * Retorna o novo Jornal desbloqueado, ou null se nenhum novo jornal foi liberado.
     */
    public Jornal concluirCasamentoComDecoracao(OpcaoDecoracao opcao) {
        this.saldo -= opcao.getCusto();
        this.saldo += opcao.getRecompensa();
        this.casamentosConcluidos++;
        this.ultimaDecoracaoComprada = opcao;
        this.casamentoEmPreparacao = false;

        if ("CORRETO".equals(opcao.getNivelAcerto())) {
            this.pontuacao += 1000;
        } else if ("PARCIAL".equals(opcao.getNivelAcerto())) {
            this.pontuacao += 500;
        } else {
            this.pontuacao += 100;
        }

        Jornal novoJornal = null;
        if (opcao.geraJornal() && jornaisColetados.size() < RepositorioJogo.getJornais().size()) {
            novoJornal = RepositorioJogo.getJornais().get(jornaisColetados.size());
            jornaisColetados.add(novoJornal);
            this.pontuacao += 300;
        }

        this.diaAtual++;
        notificarMudancas();
        return novoJornal;
    }

    public void comprarArma(Arma arma) {
        this.saldo -= arma.getPreco();
        this.armaEquipada = arma;
        notificarMudancas();
    }

    public void aplicarPenalidadeErroAlvo(double percentualPerdaDinheiro) {
        this.armaEquipada = null;
        if (percentualPerdaDinheiro > 0) {
            this.saldo = Math.max(0, this.saldo * (1.0 - percentualPerdaDinheiro));
        }
        notificarMudancas();
    }

    public boolean podeDefinirAlvo() {
        return jornaisColetados.size() >= RepositorioJogo.getJornais().size() && armaEquipada != null;
    }

    public boolean todosJornaisColetados() {
        return jornaisColetados.size() >= RepositorioJogo.getJornais().size();
    }

    public void registrarVitoria() {
        this.pontuacao += 5000 + (int) (this.saldo / 100);
        this.partidaFinalizada = true;
        notificarMudancas();
    }

    public void notificarMudancas() {
        if (listenerGameplay != null) {
            listenerGameplay.run();
        }
        if (listenerInventario != null) {
            listenerInventario.run();
        }
    }

    public Jogador getJogadorAtual() {
        return jogadorAtual;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getPontuacao() {
        return pontuacao;
    }

    public int getDiaAtual() {
        return diaAtual;
    }

    public int getCasamentosConcluidos() {
        return casamentosConcluidos;
    }

    public boolean isIntroducaoExibida() {
        return introducaoExibida;
    }

    public void setIntroducaoExibida(boolean introducaoExibida) {
        this.introducaoExibida = introducaoExibida;
    }

    public boolean isCasamentoEmPreparacao() {
        return casamentoEmPreparacao;
    }

    public OpcaoDecoracao getUltimaDecoracaoComprada() {
        return ultimaDecoracaoComprada;
    }

    public Arma getArmaEquipada() {
        return armaEquipada;
    }

    public List<Jornal> getJornaisColetados() {
        return Collections.unmodifiableList(jornaisColetados);
    }

    public String getAreaAtual() {
        return areaAtual;
    }

    public void setAreaAtual(String areaAtual) {
        this.areaAtual = areaAtual;
        notificarMudancas();
    }

    public boolean isPartidaFinalizada() {
        return partidaFinalizada;
    }

    public boolean isBancoDisponivel() {
        return bancoDisponivel;
    }

    public void setBancoDisponivel(boolean bancoDisponivel) {
        this.bancoDisponivel = bancoDisponivel;
    }

    public void setListenerGameplay(Runnable listenerGameplay) {
        this.listenerGameplay = listenerGameplay;
    }

    public void setListenerInventario(Runnable listenerInventario) {
        this.listenerInventario = listenerInventario;
    }
}
