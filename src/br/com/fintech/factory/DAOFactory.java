package br.com.fintech.factory;

import br.com.fintech.dao.DespesaDAO;
import br.com.fintech.dao.ReceitaDAO;
import br.com.fintech.dao.UsuarioDAO;
import br.com.fintech.dao.impl.OracleDespesaDAO;
import br.com.fintech.dao.impl.OracleReceitaDAO;
import br.com.fintech.dao.impl.OracleUsuarioDAO;

public class DAOFactory {
	
	public static ReceitaDAO getReceitaDAO() {
		return new OracleReceitaDAO();
	}
	
	public static DespesaDAO getDespesaDAO() {
		return new OracleDespesaDAO();
	}
	
	public static UsuarioDAO getUsuarioDAO() {
		return new OracleUsuarioDAO();
	}
}
