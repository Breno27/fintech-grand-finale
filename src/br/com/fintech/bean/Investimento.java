package br.com.fintech.bean;

public class Investimento {
    private int codigoInvestimento;
    private String descricaoInvestimento;
    private double valorInvestido;
    private double rendimento;

    public Investimento(int codigoInvestimento, int codigoUsuario, String descricaoInvestimento, double valorInvestido, double rendimento) {
        this.codigoInvestimento = codigoInvestimento;
        this.descricaoInvestimento = descricaoInvestimento;
        this.valorInvestido = valorInvestido;
        this.rendimento = rendimento;
    }

    public void setDescricaoInvestimento(String descricaoInvestimento) {
        this.descricaoInvestimento = descricaoInvestimento;
    }

    public void setValorInvestido(int valorInvestido) {
        this.valorInvestido = valorInvestido;
    }

    public void setRendimento(int rendimento) {
        this.rendimento = rendimento;
    }

    public String getDescricaoInvestimento() {
        return descricaoInvestimento;
    }

    public double getValorInvestido() {
        return valorInvestido;
    }

    public double getRendimento() {
        return rendimento;
    }

}
