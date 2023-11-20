package br.com.fintech.bean;

import java.util.Calendar;
import java.util.List;

public class Receita extends Transacao {
	
    private int codigoRecebimento;
    private TipoRecebimento tipoRecebimento;

    public Receita() {
    	super();
    }
    
	public Receita(int codigoRecebimento, Calendar data,
			double valor, TipoRecebimento tipoRecebimento) {
		super.setData(data);
		super.setValor(valor);
		this.codigoRecebimento = codigoRecebimento;
		this.tipoRecebimento = tipoRecebimento;
	}

	public int getCodigoRecebimento() {
		return codigoRecebimento;
	}

	public void setCodigoRecebimento(int codigoRecebimento) {
		this.codigoRecebimento = codigoRecebimento;
	}

	public TipoRecebimento getTipoRecebimento() {
		return tipoRecebimento;
	}

	public void setTipoRecebimento(TipoRecebimento tipoRecebimento) {
		this.tipoRecebimento = tipoRecebimento;
	}
	
	public Double somaReceitas(List<Receita> receitas) {
		Double totalReceitas = receitas.stream()
				.mapToDouble(receita -> receita.getValor())
				.sum();
		return totalReceitas;
	}
    
}
