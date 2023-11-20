<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>   
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
  <a class="navbar-brand" href="home.jsp">Fintech</a>
  <button class="navbar-toggler" type="button" data-toggle="collapse" data-target="#navbarSupportedContent" aria-controls="navbarSupportedContent" aria-expanded="false" aria-label="Toggle navigation">
    <span class="navbar-toggler-icon"></span>
  </button>

  <div class="collapse navbar-collapse" id="navbarSupportedContent">
    <ul class="navbar-nav mr-auto">
      <li class="nav-item">
        <a class="nav-link" href="receita?acao=abrir-form-cadastro">Cadastro Receita</a>
      </li>
      <li class="nav-item">
        <a class="nav-link" href="receita?acao=listar">Receitas</a>
      </li>
      <li class="nav-item">
        <a class="nav-link" href="despesa?acao=abrir-form-cadastro">Cadastro Despesa</a>
      </li>
      <li class="nav-item">
        <a class="nav-link" href="despesa?acao=listar">Despesas</a>
      </li>
    </ul>
  </div>
</nav>