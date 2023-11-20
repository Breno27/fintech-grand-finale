package br.com.fintech.dao;

import java.util.Date;
import java.util.List;

import br.com.fintech.bean.ResultadoConsulta;

public interface ResultadoConsultaDAO {
	List<ResultadoConsulta> obterResultados(Date dataInicial, Date dataFinal);
}
