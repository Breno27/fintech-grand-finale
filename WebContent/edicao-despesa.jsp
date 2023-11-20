<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Atualização de Despesa</title>
<%@ include file="header.jsp" %>
</head>
<body>
<%@ include file="menu.jsp" %>
<div class="container">
	<h1>Edição de Despesa</h1>
	<form action="despesa" method="post">
		<input type="hidden" value="editar" name="acao">
		<input type="hidden" value="${despesa.codigoDespesa}" name="codigo">
		<div class="form-group">
			<label for="id-despesa">Data de Despesa</label>
			<input type="text" name="despesa" id="id-despesa" class="form-control" 
				value='<fmt:formatDate value="${despesa.data.time}" pattern="dd/MM/yyyy"/>'>
		</div>
		<div class="form-group">
			<label for="id-tipo-despesa">Tipo de Despesa</label>
			<select name="tipo-despesa" id="id-tipo-despesa" class="form-control">
				<option value="0">Selecione</option>
				<c:forEach items="${tipoDespesa}" var="td">
					<c:if test="${td.codigo == despesa.tipoDespesa.codigo}">
						<option value="${td.codigo}" selected>${td.nome}</option>
					</c:if>
					<c:if test="${td.codigo != despesa.tipoDespesa.codigo}">
						<option value="${td.codigo}" >${td.nome}</option>
					</c:if>
				</c:forEach>
			</select>
		</div>
		<div class="form-group">
			<label for="id-valor">Valor</label>
			<input type="text" name="valor" id="id-valor" class="form-control" value="${despesa.valor}">
		</div>
		<input type="submit" value="Salvar" class="btn btn-primary">
		<a href="despesa?acao=listar" class="btn btn-danger">Cancelar</a>
	</form>
</div>
<%@ include file="footer.jsp" %>
</body>
</html>