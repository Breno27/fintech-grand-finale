package br.com.fintech.bean;

import java.util.Arrays;

public enum TipoRecebimento {
    SALARIO(1, "Salário"),
    MESADA(2, "Mesada"),
    FREELANCE(3, "Freelance"),
    OUTROS(4, "Outros");
	
	private final Integer codigo;
	private final String nome;

	TipoRecebimento(Integer codigo, String nome) {
		this.codigo = codigo;
		this.nome = nome;
	}

	public Integer getCodigo() {
		return codigo;
	}

	public String getNome() {
		return nome;
	}
	
	public static TipoRecebimento getTipoRecebimento(Integer codigo) {
		return Arrays.stream(TipoRecebimento.values())
				.filter(tipo -> tipo.codigo.equals(codigo))
				.findFirst()
				.orElse(TipoRecebimento.OUTROS);
	}
	
}