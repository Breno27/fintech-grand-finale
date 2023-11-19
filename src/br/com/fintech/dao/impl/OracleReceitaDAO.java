package br.com.fintech.dao.impl;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import br.com.fintech.bean.Receita;
import br.com.fintech.bean.TipoRecebimento;
import br.com.fintech.dao.ReceitaDAO;
import br.com.fintech.exception.DBException;
import br.com.fintech.singleton.ConnectionManager;

public class OracleReceitaDAO implements ReceitaDAO {
	
	private Connection conexao;

	@Override
	public void cadastrar(Receita receita) throws DBException {
		PreparedStatement stmt = null;
		
		try {
			conexao = ConnectionManager.getInstance().getConnection();
			String sql = """
					INSERT INTO RECEBIMENTO 
					(CD_RECEBIMENTO, ID_TP_RECEB, DT_RECEBIMENTO, VL_RECEBIMENTO) 
					VALUES (SQ_RECEBIMENTO.NEXTVAL, ?, ?, ?)
					""";
			stmt = conexao.prepareStatement(sql);
			stmt.setInt(1, receita.getTipoRecebimento().getCodigo());
			Date data = new Date(receita.getData().getTimeInMillis());
			stmt.setDate(2, data);
			stmt.setDouble(3, receita.getValor());
			
			stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			throw new DBException("Erro ao cadastradar recebimento.");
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
	public void atualizar(Receita receita) throws DBException {
		PreparedStatement stmt = null;
		
		try {
			conexao = ConnectionManager.getInstance().getConnection();
			String sql = "UPDATE RECEBIMENTO SET ID_TP_RECEB = ?, DT_RECEBIMENTO = ?, VL_RECEBIMENTO = ? WHERE CD_RECEBIMENTO = ?";
			stmt = conexao.prepareStatement(sql);
			stmt.setInt(1, receita.getTipoRecebimento().getCodigo());
			Date data = new Date(receita.getData().getTimeInMillis());
			stmt.setDate(2, data);
			stmt.setDouble(3, receita.getValor());
			stmt.setInt(4, receita.getCodigoRecebimento());
			
			stmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
			throw new DBException("Erro ao atualizar recebimento.");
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
	public void remover(int codigoRecebimento) throws DBException {
		PreparedStatement stmt = null;

		try {
			conexao = ConnectionManager.getInstance().getConnection();
			String sql = "DELETE FROM RECEBIMENTO WHERE CD_RECEBIMENTO = ?";
			stmt = conexao.prepareStatement(sql);
			stmt.setInt(1, codigoRecebimento);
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
	public Receita buscar(int codigoRecebimento) {
		Receita receita = null;
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			conexao = ConnectionManager.getInstance().getConnection();
			stmt = conexao.prepareStatement("SELECT "
					+ "CD_RECEBIMENTO, "
					+ "DT_RECEBIMENTO, "
					+ "VL_RECEBIMENTO, "
					+ "ID_TP_RECEB "
					+ "FROM RECEBIMENTO "
					+ "WHERE CD_RECEBIMENTO = ?");
			
			stmt.setInt(1, codigoRecebimento);
			rs = stmt.executeQuery();

			if (rs.next()){
				int codigo = rs.getInt("CD_RECEBIMENTO");
				Date data = rs.getDate("DT_RECEBIMENTO");
				double valor = rs.getDouble("VL_RECEBIMENTO");
				int idRecebimento = rs.getInt("ID_TP_RECEB");
				
				Calendar dataRecebimento = Calendar.getInstance();
				dataRecebimento.setTimeInMillis(data.getTime());
				
				TipoRecebimento tipoRecebimento = TipoRecebimento.getTipoRecebimento(idRecebimento);
				receita = new Receita(codigo, dataRecebimento, valor, tipoRecebimento);
				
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
		return receita;
	}

	@Override
	public List<Receita> listar() {
		List<Receita> lista = new ArrayList<Receita>();
		PreparedStatement stmt = null;
		ResultSet rs = null;
		try {
			conexao = ConnectionManager.getInstance().getConnection();
			stmt = conexao.prepareStatement("SELECT * FROM RECEBIMENTO");
			rs = stmt.executeQuery();

			while (rs.next()) {
				int codigo = rs.getInt("CD_RECEBIMENTO");
				Date data = rs.getDate("DT_RECEBIMENTO");
				double valor = rs.getDouble("VL_RECEBIMENTO");
				int idRecebimento = rs.getInt("ID_TP_RECEB");
				
				Calendar dataRecebimento = Calendar.getInstance();
				dataRecebimento.setTimeInMillis(data.getTime());				
				
				TipoRecebimento tipoRecebimento = TipoRecebimento.getTipoRecebimento(idRecebimento);
				Receita receita = new Receita(codigo, dataRecebimento, valor, tipoRecebimento);
				lista.add(receita);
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
