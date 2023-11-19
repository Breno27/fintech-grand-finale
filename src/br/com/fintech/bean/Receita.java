package br.com.fintech.bean;

import java.util.Calendar;
import java.util.Objects;

public class Receita extends Transacao {
	
    private int codigoRecebimento;
    private double valorRecebimento;
    private TipoRecebimento tipoRecebimento;

    public Receita() {
    	super();
    }
    
	public Receita(int codigoRecebimento, Calendar data,
			double valorRecebimento, TipoRecebimento tipoRecebimento) {
		super.setData(data);
		this.codigoRecebimento = codigoRecebimento;
		this.valorRecebimento = valorRecebimento;
		this.tipoRecebimento = tipoRecebimento;
	}

	public int getCodigoRecebimento() {
		return codigoRecebimento;
	}

	public void setCodigoRecebimento(int codigoRecebimento) {
		this.codigoRecebimento = codigoRecebimento;
	}

	public double getValorRecebimento() {
		return valorRecebimento;
	}

	public void setValorRecebimento(double valorRecebimento) {
		this.valorRecebimento = valorRecebimento;
	}

	public TipoRecebimento getTipoRecebimento() {
		return tipoRecebimento;
	}

	public void setTipoRecebimento(TipoRecebimento tipoRecebimento) {
		this.tipoRecebimento = tipoRecebimento;
	}
    
}
