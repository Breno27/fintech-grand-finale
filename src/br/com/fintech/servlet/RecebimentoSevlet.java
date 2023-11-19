package br.com.fintech.servlet;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.com.fintech.bean.Receita;
import br.com.fintech.bean.TipoRecebimento;
import br.com.fintech.dao.ReceitaDAO;
import br.com.fintech.exception.DBException;
import br.com.fintech.factory.DAOFactory;

@WebServlet("/recebimento")
public class RecebimentoSevlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   public ReceitaDAO receitaDao;
	
    @Override
	public void init() throws ServletException {
		super.init();
		receitaDao = DAOFactory.getReceitaDAO();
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
			editar(request,response);
			break;
		case "excluir":
			excluir(request, response);
			break;
		}
    }
    
		
	private void excluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int codigo = Integer.parseInt(request.getParameter("codigo"));
		try {
			receitaDao.remover(codigo);
			request.setAttribute("msg", "Receita removida!");
		} catch (DBException e) {
			e.printStackTrace();
			request.setAttribute("erro", "Erro ao excluir");
		}
		listar(request,response);
		
	}

	private void editar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			int codigo = Integer.parseInt(request.getParameter("codigo"));
			double valor = Double.parseDouble(request.getParameter("valor"));
			int idRecebimento = Integer.parseInt(request.getParameter("idRecebimento"));
			
			SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
			
			Calendar dataRecebimento = Calendar.getInstance();
			dataRecebimento.setTime(format.parse(request.getParameter("recebimento")));
			

			TipoRecebimento tipoRecebimento = TipoRecebimento.getTipoRecebimento(idRecebimento);
			Receita receita = new Receita(0, dataRecebimento, valor, tipoRecebimento);
			receitaDao.atualizar(receita);

			request.setAttribute("msg", "Receita atualizada!");
		} catch (DBException db) {
			db.printStackTrace();
			request.setAttribute("erro", "Erro ao atualizar");
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("erro", "Por favor, valide os dados");
		}
		listar(request,response);
	}

	private void cadastrar(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			
			double valor = Double.parseDouble(request.getParameter("valor"));
			int idRecebimento = Integer.parseInt(request.getParameter("tipo-recebimento"));
			
			SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");
			
			Calendar dataRecebimento = Calendar.getInstance();
			dataRecebimento.setTime(format.parse(request.getParameter("recebimento")));
			

			TipoRecebimento tipoRecebimento = TipoRecebimento.getTipoRecebimento(idRecebimento);
			Receita receita = new Receita(0, dataRecebimento, valor, tipoRecebimento);
			
			receitaDao.cadastrar(receita);

			request.setAttribute("msg", "Receita cadastrada!");
		} catch (DBException db) {
			db.printStackTrace();
			request.setAttribute("erro", "Erro ao cadastrar");
		} catch (Exception e) {
			e.printStackTrace();
			request.setAttribute("erro", "Por favor, valide os dados");
		}
		abrirFormCadastro(request, response);
	}
	
    private void abrirFormEdicao(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	int codigo = Integer.parseInt(request.getParameter("codigo"));
		Receita receita = receitaDao.buscar(codigo);
		request.setAttribute("receita", receita);
		carregarTipoRecebimento(request);
		request.getRequestDispatcher("edicao-receita.jsp").forward(request, response);
		
	}

	private void abrirFormCadastro(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {
//		carregarTipoRecebimento(request);
		request.setAttribute("tipoRecebimento", TipoRecebimento.values());
		request.getRequestDispatcher("cadastro-receita.jsp").forward(request, response);
	}
	
    private void carregarTipoRecebimento(HttpServletRequest request) {
		List<TipoRecebimento> lista = Arrays.asList(TipoRecebimento.values());
		request.setAttribute("tipoRecebimento", lista);
	}
	
	private void listar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		List<Receita> lista = receitaDao.listar();
		request.setAttribute("receitas", lista);
		request.getRequestDispatcher("lista-receita.jsp").forward(request, response);
	}
	

}
