package model;

/**
 * Representa um recorte de jornal colecionavel na Prancheta.
 */
public class Jornal {

    private final int numero;
    private final String veiculoEData;
    private final String manchete;
    private final String corpo;
    private final boolean verdadeiro;

    public Jornal(int numero, String veiculoEData, String manchete, String corpo, boolean verdadeiro) {
        this.numero = numero;
        this.veiculoEData = veiculoEData;
        this.manchete = manchete;
        this.corpo = corpo;
        this.verdadeiro = verdadeiro;
    }

    public int getNumero() {
        return numero;
    }

    public String getVeiculoEData() {
        return veiculoEData;
    }

    public String getManchete() {
        return manchete;
    }

    public String getCorpo() {
        return corpo;
    }

    public boolean isVerdadeiro() {
        return verdadeiro;
    }

    public String getTituloCheckBox() {
        return "Jornal " + numero + " - " + manchete;
    }
}
