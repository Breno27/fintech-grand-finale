<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>Atualização de Receita</title>
<%@ include file="header.jsp" %>
</head>
<body>
<%@ include file="menu.jsp" %>
<div class="container">
	<h1>Edição de Receita</h1>
	<form action="receita" method="post">
		<input type="hidden" value="editar" name="acao">
		<input type="hidden" value="${receita.codigoRecebimento}" name="codigo">
		<div class="form-group">
			<label for="id-recebimento">Data de Recebimento</label>
			<input type="text" name="recebimento" id="id-recebimento" class="form-control" 
				value='<fmt:formatDate value="${receita.data.time}" pattern="dd/MM/yyyy"/>'>
		</div>
		<div class="form-group">
			<label for="id-tipo-recebimento">Tipo de Recebimento</label>
			<select name="tipo-recebimento" id="id-tipo-recebimento" class="form-control">
				<option value="0">Selecione</option>
				<c:forEach items="${tipoRecebimento}" var="tr">
					<c:if test="${tr.codigo == receita.tipoRecebimento.codigo}">
						<option value="${tr.codigo}" selected>${tr.nome}</option>
					</c:if>
					<c:if test="${tr.codigo != receita.tipoRecebimento.codigo}">
						<option value="${tr.codigo}" >${tr.nome}</option>
					</c:if>
				</c:forEach>
			</select>
		</div>
		<div class="form-group">
			<label for="id-valor">Valor</label>
			<input type="text" name="valor" id="id-valor" class="form-control" value="${receita.valor}">
		</div>
		<input type="submit" value="Salvar" class="btn btn-primary">
		<a href="receita?acao=listar" class="btn btn-danger">Cancelar</a>
	</form>
</div>
<%@ include file="footer.jsp" %>
</body>
</html>