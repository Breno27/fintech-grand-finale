package br.com.fintech.factory;

import br.com.fintech.dao.ReceitaDAO;
import br.com.fintech.dao.impl.OracleReceitaDAO;

public class DAOFactory {
	
	public static ReceitaDAO getReceitaDAO() {
		return new OracleReceitaDAO();
	}
}
