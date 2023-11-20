package br.com.fintech.dao.impl;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import br.com.fintech.bean.Despesa;
import br.com.fintech.bean.TipoDespesa;
import br.com.fintech.dao.DespesaDAO;
import br.com.fintech.exception.DBException;
import br.com.fintech.singleton.ConnectionManager;

public class OracleDespesaDAO implements DespesaDAO {

	private Connection conexao;

	@Override
	public void cadastrar(Despesa despesa) throws DBException {
		PreparedStatement stmt = null;
		
		try {
			conexao = ConnectionManager.getInstance().getConnection();
			String sql = """
					INSERT INTO DESPESA 
					(CD_DESPESA, ID_TP_DESPESA, DT_DESPESA, VL_DESPESA) 
					VALUES (SQ_RECEBIMENTO.NEXTVAL, ?, ?, ?)
					""";
			stmt = conexao.prepareStatement(sql);
			stmt.setInt(1, despesa.getTipoDespesa().getCodigo());
			Date data = new Date(despesa.getData().getTimeInMillis());
			stmt.setDate(2, data);
			stmt.setDouble(3, despesa.getValor());
			
			stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			throw new DBException("Erro ao cadastradar despesa.");
		} finally {
			try {
				stmt.close();
				conexao.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
	}

	@Override
	public void atualizar(Despesa despesa) throws DBException {
		PreparedStatement stmt = null;
		
		try {
			conexao = ConnectionManager.getInstance().getConnection();
			String sql = "UPDATE DESPESA SET ID_TP_DESPESA = ?, DT_DESPESA = ?, VL_DESPESA = ? WHERE CD_DESPESA = ?";
			stmt = conexao.prepareStatement(sql);
			stmt.setInt(1, despesa.getTipoDespesa().getCodigo());
			Date data = new Date(despesa.getData().getTimeInMillis());
			stmt.setDate(2, data);
			stmt.setDouble(3, despesa.getValor());
			stmt.setInt(4, despesa.getCodigoDespesa());
			
			stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			throw new DBException("Erro ao atualizar despesa.");
		} finally {
			try {
				stmt.close();
				conexao.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
	}

	@Override
	public void remover(int codigoDespesa) throws DBException {
		PreparedStatement stmt = null;

		try {
			conexao = ConnectionManager.getInstance().getConnection();
			String sql = "DELETE FROM DESPESA WHERE CD_DESPESA = ?";
			stmt = conexao.prepareStatement(sql);
			stmt.setInt(1, codigoDespesa);
			stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			throw new DBException("Erro ao remover.");
		} finally {
			try {
				stmt.close();
				conexao.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		
	}

	@Override
	public Despesa buscar(int codigoDespesa) {
		Despesa despesa = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			conexao = ConnectionManager.getInstance().getConnection();
			stmt = conexao.prepareStatement("SELECT "
					+ "CD_DESPESA, "
					+ "DT_DESPESA, "
					+ "VL_DESPESA, "
					+ "ID_TP_DESPESA "
					+ "FROM DESPESA "
					+ "WHERE CD_DESPESA = ?");
			
			stmt.setInt(1, codigoDespesa);
			rs = stmt.executeQuery();

			if (rs.next()){
				int codigo = rs.getInt("CD_DESPESA");
				Date data = rs.getDate("DT_DESPESA");
				double valor = rs.getDouble("VL_DESPESA");
				int idDespesa= rs.getInt("ID_TP_DESPESA");
				
				Calendar dataDespesa = Calendar.getInstance();
				dataDespesa.setTimeInMillis(data.getTime());
				
				TipoDespesa tipoDespesa = TipoDespesa.getTipoDespesa(idDespesa);
				despesa = new Despesa(codigo, dataDespesa, valor, tipoDespesa);
				
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				stmt.close();
				rs.close();
				conexao.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return despesa;
	}

	@Override
	public List<Despesa> listar() {
		List<Despesa> lista = new ArrayList<Despesa>();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			conexao = ConnectionManager.getInstance().getConnection();
			stmt = conexao.prepareStatement("SELECT * FROM DESPESA");
			rs = stmt.executeQuery();

			while (rs.next()) {
				int codigo = rs.getInt("CD_DESPESA");
				Date data = rs.getDate("DT_DESPESA");
				double valor = rs.getDouble("VL_DESPESA");
				int idDespesa = rs.getInt("ID_TP_DESPESA");
				
				Calendar dataDespesa = Calendar.getInstance();
				dataDespesa.setTimeInMillis(data.getTime());				
				
				TipoDespesa tipoDespesa = TipoDespesa.getTipoDespesa(idDespesa);
				Despesa despesa = new Despesa(codigo, dataDespesa, valor, tipoDespesa);
				lista.add(despesa);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}finally {
			try {
				stmt.close();
				rs.close();
				conexao.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return lista;
	}
	
}
