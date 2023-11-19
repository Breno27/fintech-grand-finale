package br.com.fintech.bean;

import java.util.Calendar;

public abstract class Transacao {
    private double valor;
    private Calendar data;

    public Transacao() {
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public Calendar getData() {
        return data;
    }

    public void setData(Calendar data) {
        this.data = data;
    }

}
