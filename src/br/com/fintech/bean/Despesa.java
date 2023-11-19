package br.com.fintech.bean;

import java.util.Calendar;
import java.util.Objects;

public class Despesa extends Transacao {
	
    private int codigoDespesa;
    private int codigoTipoDespesa;
    private TipoDespesa tipoDespesa;
	
    public Despesa() {
		super();
	}
    
	public Despesa(int codigoDespesa, int codigoUsuario, int codigoTipoDespesa, Calendar data, 
			double valor, TipoDespesa tipoDespesa) {
		super.setData(data);
		super.setValor(valor);
		this.codigoDespesa = codigoDespesa;
		this.codigoTipoDespesa = codigoTipoDespesa;
		this.tipoDespesa = tipoDespesa;
	}

	public int getCodigoDespesa() {
		return codigoDespesa;
	}

	public void setCodigoDespesa(int codigoDespesa) {
		this.codigoDespesa = codigoDespesa;
	}

	public int getCodigoTipoDespesa() {
		return codigoTipoDespesa;
	}

	public void setCodigoTipoDespesa(int codigoTipoDespesa) {
		this.codigoTipoDespesa = codigoTipoDespesa;
	}

	public TipoDespesa getTipoDespesa() {
		return tipoDespesa;
	}

	public void setTipoDespesa(TipoDespesa tipoDespesa) {
		this.tipoDespesa = tipoDespesa;
	}

    
}
