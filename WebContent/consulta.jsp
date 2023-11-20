<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Home</title>
    <%@ include file="header.jsp" %>
</head>
<body>

<%@ include file="menu.jsp" %>
<div class="container mt-3">
    <h3>Consulta</h3>
    
    <form id="dateRangeForm" action="consulta" method="post">
        <div class="form-row">
            <div class="col-md-6 mb-3">
                <label for="startDate">Data Inicial:</label>
                <input type="date" class="form-control" id="startDate" name="startDate" required>
            </div>
            <div class="col-md-6 mb-3">
                <label for="endDate">Data Final:</label>
                <input type="date" class="form-control" id="endDate" name="endDate" required>
            </div>
        </div>
        
        <button class="btn btn-primary" type="submit">Consultar</button>
    </form>

    <table class="table table-home mt-3">
        <thead>
            <tr>
                <th scope="col"></th>
                <th scope="col">Recebimentos</th>
                <th scope="col">Gastos</th>
                <th scope="col">Saldo Final</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="r" items="${resultados}">
			    <tr>
			        <th scope="row">
			            <fmt:parseDate value="${r.mesDespesa}/01/${r.anoDespesa}" var="formattedDate" pattern="MM/dd/yyyy"/>
			            <fmt:formatDate value="${formattedDate}" pattern="MMMM"/>
			        </th>
			        <td>R$ <fmt:formatNumber value="${r.totalDespesa}" /></td>
			        <td>R$ <fmt:formatNumber value="${r.totalRecebimento}" /></td>
			        <td>R$ <fmt:formatNumber value="${r.saldoFinal}" /></td>
			    </tr>
			</c:forEach>
        </tbody>
    </table>

    <%@ include file="footer.jsp" %>
</div>
</body>
</html>
