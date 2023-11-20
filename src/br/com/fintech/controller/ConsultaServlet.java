package br.com.fintech.controller;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import br.com.fintech.bean.ResultadoConsulta;
import br.com.fintech.dao.ResultadoConsultaDAO;
import br.com.fintech.factory.DAOFactory;

@WebServlet("/consulta")
public class ConsultaServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	public ResultadoConsultaDAO resultadoConsultaDao;

	@Override
	public void init() throws ServletException {
		super.init();
		resultadoConsultaDao = DAOFactory.getResultadoConsultaDAO();
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String startDateString = request.getParameter("startDate");
        String endDateString = request.getParameter("endDate");

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("y-MM-yyyy");
            Date startDate = sdf.parse(startDateString);
            Date endDate = sdf.parse(endDateString);

            List<ResultadoConsulta> resultados = resultadoConsultaDao.obterResultados(startDate, endDate);

            request.setAttribute("resultados", resultados);
            request.setAttribute("startDate", startDateString);
            request.setAttribute("endDate", endDateString);

            request.getRequestDispatcher("consulta.jsp").forward(request, response);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("consulta.jsp").forward(request, response);
    }

}
