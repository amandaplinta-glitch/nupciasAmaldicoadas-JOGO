package com.mycompany.nupciasamaldicoadas.util;

import com.mycompany.nupciasamaldicoadas.model.Jogador;
import com.mycompany.nupciasamaldicoadas.model.Jornal;
import java.util.ArrayList;
import java.util.List;

public class SessaoJogo {
    private static Jogador jogadorAtual;
    private static List<Jornal> jornaisColetados = new ArrayList<>();
    private static String anotacoesDetetive = "";

    public static Jogador getJogadorAtual() {
        return jogadorAtual;
    }

    public static void setJogadorAtual(Jogador jogador) {
        jogadorAtual = jogador;
        jornaisColetados.clear();
        anotacoesDetetive = "";
    }

    public static List<Jornal> getJornaisColetados() {
        return jornaisColetados;
    }

    public static void adicionarJornal(Jornal j) {
        for (Jornal existente : jornaisColetados) {
            if (existente.getNumero() == j.getNumero()) return;
        }
        jornaisColetados.add(j);
    }

    public static String getAnotacoesDetetive() {
        return anotacoesDetetive;
    }

    public static void setAnotacoesDetetive(String texto) {
        anotacoesDetetive = texto;
    }
}
