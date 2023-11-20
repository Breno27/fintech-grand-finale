package br.com.fintech.bean;

import java.util.Calendar;
import java.util.Objects;

public class Despesa extends Transacao {
	
    private int codigoDespesa;
    private TipoDespesa tipoDespesa;
	
    public Despesa() {
		super();
	}
    
	public Despesa(int codigoDespesa, Calendar data,
			double valor, TipoDespesa tipoDespesa) {
		super.setData(data);
		super.setValor(valor);
		this.codigoDespesa = codigoDespesa;
		this.tipoDespesa = tipoDespesa;
	}

	public int getCodigoDespesa() {
		return codigoDespesa;
	}

	public void setCodigoDespesa(int codigoDespesa) {
		this.codigoDespesa = codigoDespesa;
	}

	public TipoDespesa getTipoDespesa() {
		return tipoDespesa;
	}

	public void setTipoDespesa(TipoDespesa tipoDespesa) {
		this.tipoDespesa = tipoDespesa;
	}

    
}
