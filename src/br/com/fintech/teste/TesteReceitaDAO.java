package br.com.fintech.teste;

import java.util.Calendar;
import java.util.List;

import br.com.fintech.bean.Receita;
import br.com.fintech.bean.TipoRecebimento;
import br.com.fintech.dao.ReceitaDAO;
import br.com.fintech.exception.DBException;
import br.com.fintech.factory.DAOFactory;

public class TesteReceitaDAO {

	public static void main(String[] args) {
		
		ReceitaDAO dao = DAOFactory.getReceitaDAO();
		
		List<Receita> lista = dao.listar();
		if(!lista.isEmpty()) {
			lista.forEach(recebimento -> {
				try {
					dao.remover(recebimento.getCodigoRecebimento());
				} catch (DBException e) {
					e.printStackTrace();
				}
			});
		}
		
		Receita receita = new Receita(0, Calendar.getInstance(), 20.2, TipoRecebimento.OUTROS);
		System.out.println(receita.getValor());
		
		try {
			dao.cadastrar(receita);
			System.out.println("Receita cadastrada.");
		} catch (DBException e) {
			e.printStackTrace();
		}
		
		System.out.println(receita.getValor());
		
		receita = dao.buscar(receita.getCodigoRecebimento());
		System.out.println(dao.buscar(receita.getCodigoRecebimento()));
		receita.setValor(600);
		receita.setTipoRecebimento(TipoRecebimento.FREELANCE);
		try {
			dao.atualizar(receita);
			System.out.println("Receita atualizada.");
		} catch (DBException e) {
			e.printStackTrace();
		}
		
		List<Receita> novaLista = dao.listar();
		
		novaLista.forEach(recebimento -> System.out.println(recebimento.getTipoRecebimento().getNome() + " " + recebimento.getValor() + " " + recebimento.getData().getTimeInMillis()));
		
		try {
			dao.remover(4);
			System.out.println("Receita removida.");
		} catch (DBException e) {
			e.printStackTrace();
		}

	}

}
