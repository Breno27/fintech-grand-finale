package br.com.fintech.controller;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.com.fintech.bean.Despesa;
import br.com.fintech.bean.TipoDespesa;
import br.com.fintech.dao.DespesaDAO;
import br.com.fintech.exception.DBException;
import br.com.fintech.factory.DAOFactory;


@WebServlet("/despesa")
public class DespesaServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public DespesaDAO despesaDao;

	@Override
	public void init() throws ServletException {
		super.init();
		despesaDao = DAOFactory.getDespesaDAO();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String acao = request.getParameter("acao");

		switch (acao) {
		case "listar":
			listar(request, response);
			break;
		case "abrir-form-edicao":
			abrirFormEdicao(request, response);
			break;
		case "abrir-form-cadastro":
			abrirFormCadastro(request, response);
			break;
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String acao = request.getParameter("acao");

		switch (acao) {
		case "cadastrar":
			cadastrar(request, response);
			break;
		case "editar":
			editar(request, response);
			break;
		case "excluir":
			excluir(request, response);
			break;
		}
	}

	private void excluir(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int codigo = Integer.parseInt(request.getParameter("codigo"));
		try {
			despesaDao.remover(codigo);
			request.setAttribute("msg", "Receita removida!");
		} catch (DBException e) {
			e.printStackTrace();
			request.setAttribute("erro", "Erro ao excluir");
		}
		listar(request, response);

	}

	private void editar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			int codigo = Integer.parseInt(request.getParameter("codigo"));
			double valor = Double.parseDouble(request.getParameter("valor"));
			int idDespesa = Integer.parseInt(request.getParameter("tipo-despesa"));

			SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");

			Calendar dataDespesa = Calendar.getInstance();
			dataDespesa.setTime(format.parse(request.getParameter("despesa")));

			TipoDespesa tipoDespesa = TipoDespesa.getTipoDespesa(idDespesa);
			Despesa despesa = new Despesa(codigo, dataDespesa, valor, tipoDespesa);
			despesaDao.atualizar(despesa);

			request.setAttribute("msg", "Despesa atualizada!");
		} catch (DBException db) {
			db.printStackTrace();
			request.setAttribute("erro", "Erro ao atualizar");
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("erro", "Por favor, valide os dados");
		}
		listar(request, response);
	}

	private void cadastrar(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {

			double valor = Double.parseDouble(request.getParameter("valor"));
			int idDespesa = Integer.parseInt(request.getParameter("tipo-despesa"));

			SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");

			Calendar dataDespesa = Calendar.getInstance();
			dataDespesa.setTime(format.parse(request.getParameter("despesa")));

			TipoDespesa tipoDespesa = TipoDespesa.getTipoDespesa(idDespesa);
			Despesa despesa = new Despesa(0, dataDespesa, valor, tipoDespesa);

			despesaDao.cadastrar(despesa);

			request.setAttribute("msg", "Despesa cadastrada!");
		} catch (DBException db) {
			db.printStackTrace();
			request.setAttribute("erro", "Erro ao cadastrar");
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("erro", "Por favor, valide os dados");
		}
		abrirFormCadastro(request, response);
	}

	private void abrirFormEdicao(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int codigo = Integer.parseInt(request.getParameter("codigo"));
		Despesa despesa = despesaDao.buscar(codigo);
		request.setAttribute("despesa", despesa);
		carregarTipoDespesa(request);
		request.getRequestDispatcher("edicao-despesa.jsp").forward(request, response);

	}

	private void abrirFormCadastro(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		carregarTipoDespesa(request);
		request.getRequestDispatcher("cadastro-despesa.jsp").forward(request, response);
	}

	private void carregarTipoDespesa(HttpServletRequest request) {
		List<TipoDespesa> lista = Arrays.asList(TipoDespesa.values());
		request.setAttribute("tipoDespesa", lista);
	}

	private void listar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List<Despesa> lista = despesaDao.listar();
		request.setAttribute("despesas", lista);
		Double total = lista.stream()
				.mapToDouble(despesa -> despesa.getValor())
				.sum();
		request.setAttribute("total", total);
		request.getRequestDispatcher("lista-despesa.jsp").forward(request, response);
	}

}
