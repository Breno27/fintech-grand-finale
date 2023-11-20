package br.com.fintech.factory;

import br.com.fintech.dao.DespesaDAO;
import br.com.fintech.dao.ReceitaDAO;
import br.com.fintech.dao.impl.OracleDespesaDAO;
import br.com.fintech.dao.impl.OracleReceitaDAO;

public class DAOFactory {
	
	public static ReceitaDAO getReceitaDAO() {
		return new OracleReceitaDAO();
	}
	
	public static DespesaDAO getDespesaDAO() {
		return new OracleDespesaDAO();
	}
}
