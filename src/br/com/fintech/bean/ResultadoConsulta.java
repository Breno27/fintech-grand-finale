package br.com.fintech.bean;

public class ResultadoConsulta {
    private int mesDespesa;
    private int anoDespesa;
    private double totalDespesa;
    private int mesRecebimento;
    private int anoRecebimento;
    private double totalRecebimento;

    public ResultadoConsulta(int mesDespesa, int anoDespesa, double totalDespesa,
                             int mesRecebimento, int anoRecebimento, double totalRecebimento) {
        this.mesDespesa = mesDespesa;
        this.anoDespesa = anoDespesa;
        this.totalDespesa = totalDespesa;
        this.mesRecebimento = mesRecebimento;
        this.anoRecebimento = anoRecebimento;
        this.totalRecebimento = totalRecebimento;
    }

    public int getMesDespesa() {
        return mesDespesa;
    }

    public int getAnoDespesa() {
        return anoDespesa;
    }

    public double getTotalDespesa() {
        return totalDespesa;
    }

    public int getMesRecebimento() {
        return mesRecebimento;
    }

    public int getAnoRecebimento() {
        return anoRecebimento;
    }

    public double getTotalRecebimento() {
        return totalRecebimento;
    }

    public double getSaldoFinal() {
        return totalRecebimento - totalDespesa;
    }
}
