package br.com.fintech.dao;

import java.util.List;

import br.com.fintech.bean.Despesa;
import br.com.fintech.exception.DBException;

public interface DespesaDAO {

	void cadastrar(Despesa despesa) throws DBException;
	void atualizar(Despesa despesa) throws DBException;
	void remover(int codigoDespesa) throws DBException;
	Despesa buscar(int codigoDespesa);
	List<Despesa> listar();
}
