package br.com.fintech.dao.impl;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.com.fintech.bean.ResultadoConsulta;
import br.com.fintech.dao.ResultadoConsultaDAO;
import br.com.fintech.singleton.ConnectionManager;

public class OracleResultadoConsultaDAO implements ResultadoConsultaDAO {
    
    private Connection conexao;

    @Override
    public List<ResultadoConsulta> obterResultados(java.util.Date dataInicial, java.util.Date dataFinal) {
        List<ResultadoConsulta> resultados = new ArrayList<>();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            conexao = ConnectionManager.getInstance().getConnection();
            String sql = """
                    SELECT
                        COALESCE(despesa.mes, recebimento.mes) AS MES,
                        COALESCE(despesa.ano, recebimento.ano) AS ANO,
                        COALESCE(despesa.total_despesa, 0) AS total_despesa,
                        COALESCE(recebimento.total_recebimento, 0) AS total_recebimento
                    FROM (
                        SELECT
                            EXTRACT(MONTH FROM dt_despesa) AS MES,
                            EXTRACT(YEAR FROM dt_despesa) AS ANO,
                            SUM(vl_despesa) AS total_despesa
                        FROM
                            DESPESA
                        WHERE
                            EXTRACT(MONTH FROM dt_despesa) BETWEEN EXTRACT(MONTH FROM TO_DATE(?, 'DD-MM-YYYY')) AND EXTRACT(MONTH FROM TO_DATE(?, 'DD-MM-YYYY'))
                        GROUP BY
                            EXTRACT(MONTH FROM dt_despesa),
                            EXTRACT(YEAR FROM dt_despesa)
                    ) DESPESA
                    FULL OUTER JOIN (
                        SELECT
                            EXTRACT(MONTH FROM dt_recebimento) AS MES,
                            EXTRACT(YEAR FROM dt_recebimento) AS ANO,
                            SUM(vl_recebimento) AS total_recebimento
                        FROM
                            RECEBIMENTO
                        WHERE
                            EXTRACT(MONTH FROM dt_recebimento) BETWEEN EXTRACT(MONTH FROM TO_DATE(?, 'DD-MM-YYYY')) AND EXTRACT(MONTH FROM TO_DATE(?, 'DD-MM-YYYY'))
                        GROUP BY
                            EXTRACT(MONTH FROM dt_recebimento),
                            EXTRACT(YEAR FROM dt_recebimento)
                    ) RECEBIMENTO ON despesa.mes = recebimento.mes AND despesa.ano = recebimento.ano
                    ORDER BY
                        COALESCE(despesa.ano, recebimento.ano),
                        COALESCE(despesa.mes, recebimento.mes)
                """;
            
            stmt = conexao.prepareStatement(sql);
            
            stmt.setDate(1, new Date(dataInicial.getTime()));
            stmt.setDate(2, new Date(dataFinal.getTime()));
            stmt.setDate(3, new Date(dataInicial.getTime()));
            stmt.setDate(4, new Date(dataFinal.getTime()));
            
            rs = stmt.executeQuery();

            while (rs.next()) {
                int mes = rs.getInt("mes");
                int ano = rs.getInt("ano");
                double totalDespesa = rs.getDouble("total_despesa");
                double totalRecebimento = rs.getDouble("total_recebimento");

                ResultadoConsulta resultado = new ResultadoConsulta(mes, ano, totalDespesa, 0, 0, totalRecebimento);
                
                resultados.add(resultado);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (stmt != null) {
                    stmt.close();
                }
                if (rs != null) {
                    rs.close();
                }
                if (conexao != null) {
                    conexao.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return resultados;
    }

    
}
