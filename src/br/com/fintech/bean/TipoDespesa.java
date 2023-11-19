package br.com.fintech.bean;

import java.util.Arrays;

public enum TipoDespesa {
    LUZ(1, "Luz"),
    AGUA(2, "Agua"),
    ALUGUEL(3, "Aluguel"),
    GAS(4, "Gás"),
    FACULDADE(5, "Faculdade"),
    ALIMENTACAO(6, "Alimentação"),
    ESCOLA(7, "Escola"),
    FATURA_CARTAO(8, "Fatura Cartão"),
    OUTROS(9, "Outros");
	
	private final Integer codigo;
	private final String nome;
	
	private TipoDespesa(Integer codigo, String nome) {
		this.codigo = codigo;
		this.nome = nome;
	}
	
	public Integer getCodigo() {
		return codigo;
	}
	public String getNome() {
		return nome;
	}
	
	public static TipoDespesa getTipoDespesa(Integer codigo) {
		return Arrays.stream(TipoDespesa.values())
				.filter(tipo -> tipo.codigo.equals(codigo))
				.findFirst()
				.orElse(TipoDespesa.OUTROS);
	}
	
}
