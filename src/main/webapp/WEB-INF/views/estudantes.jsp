<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib prefix="c" uri="jakarta.tags.core" %>
        <!DOCTYPE html>
        <html lang="pt">

        <head>
            <meta charset="UTF-8">
            <title>OJJ - Estudantes</title>
            <style>
                * {
                    margin: 0;
                    padding: 0;
                    box-sizing: border-box;
                }

                body {
                    font-family: 'Segoe UI', sans-serif;
                    background: #f0f2f5;
                }

                .navbar {
                    background: #1a237e;
                    color: white;
                    padding: 0 32px;
                    height: 60px;
                    display: flex;
                    align-items: center;
                    justify-content: space-between;
                }

                .navbar h2 {
                    font-size: 20px;
                }

                .navbar-links a {
                    color: white;
                    text-decoration: none;
                    margin-left: 24px;
                    font-size: 14px;
                }

                .container {
                    max-width: 1100px;
                    margin: 40px auto;
                    padding: 0 24px;
                }

                .header {
                    display: flex;
                    justify-content: space-between;
                    align-items: center;
                    margin-bottom: 24px;
                }

                .header h1 {
                    font-size: 24px;
                    color: #1a237e;
                }

                .btn {
                    padding: 10px 20px;
                    background: #1a237e;
                    color: white;
                    border: none;
                    border-radius: 8px;
                    text-decoration: none;
                    font-size: 14px;
                    font-weight: 600;
                    cursor: pointer;
                }

                .btn:hover {
                    background: #0d47a1;
                }

                .btn-danger {
                    background: #f43636;
                }

                .btn-danger:hover {
                    background: #c62828;
                }

                .btn-warning {
                    background: #ff9800;
                }

                .search-bar {
                    display: flex;
                    gap: 10px;
                    margin-bottom: 20px;
                }

                .search-bar input {
                    flex: 1;
                    padding: 10px 16px;
                    border: 2px solid #e0e0e0;
                    border-radius: 8px;
                    font-size: 14px;
                    outline: none;
                }

                .search-bar input:focus {
                    border-color: #1a237e;
                }

                table {
                    width: 100%;
                    background: white;
                    border-radius: 12px;
                    box-shadow: 0 2px 12px rgba(0, 0, 0, 0.07);
                    border-collapse: collapse;
                    overflow: hidden;
                }

                th {
                    background: #1a237e;
                    color: white;
                    padding: 14px 16px;
                    text-align: left;
                    font-size: 13px;
                }

                td {
                    padding: 14px 16px;
                    border-bottom: 1px solid #f0f0f0;
                    font-size: 14px;
                    color: #333;
                }

                tr:last-child td {
                    border-bottom: none;
                }

                tr:hover td {
                    background: #f5f7ff;
                }

                .acoes {
                    display: flex;
                    gap: 8px;
                }
            </style>
        </head>

        <body>
            <nav class="navbar">
                <h2>OJJ Sistema</h2>
                <div class="navbar-links">
                    <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
                    <a href="${pageContext.request.contextPath}/estudantes">Estudantes</a>
                    <a href="${pageContext.request.contextPath}/atendimentos">Atendimentos</a>
                    <c:if test="${sessionScope.usuarioLogado.tipo == 'ADMIN'}">
                        <a href="${pageContext.request.contextPath}/funcionarios">Funcionarios</a>
                    </c:if>
                    <a href="${pageContext.request.contextPath}/logout">Sair</a>
                </div>
            </nav>

            <div class="container">
                <div class="header">
                    <h1>Estudantes</h1>
                    <a href="${pageContext.request.contextPath}/estudantes?acao=novo" class="btn">+ Novo Estudante</a>
                </div>

                <form method="get" action="${pageContext.request.contextPath}/estudantes" class="search-bar">
                    <input type="text" name="pesquisa" placeholder="Pesquisar por nome ou numero..."
                        value="${param.pesquisa}" />
                    <button type="submit" class="btn">Pesquisar</button>
                    <a href="${pageContext.request.contextPath}/estudantes" class="btn btn-warning">Limpar</a>
                </form>

                <table>
                    <thead>
                        <tr>
                            <th>#</th>
                            <th>Nome</th>
                            <th>No Estudante</th>
                            <th>Curso</th>
                            <th>Ano</th>
                            <th>Telefone</th>
                            <th>Acoes</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="e" items="${estudantes}">
                            <tr>
                                <td>${e.id}</td>
                                <td>${e.nomeUsuario}</td>
                                <td>${e.numeroEstudante}</td>
                                <td>${e.curso}</td>
                                <td>${e.ano}o Ano</td>
                                <td>${e.telefone}</td>
                                <td class="acoes">
                                    <a href="${pageContext.request.contextPath}/estudantes?acao=editar&id=${e.id}"
                                        class="btn">Editar</a>
                                    <form method="post" action="${pageContext.request.contextPath}/estudantes"
                                        style="display:inline" onsubmit="return confirm('Confirma exclusao?')">
                                        <input type="hidden" name="acao" value="excluir" />
                                        <input type="hidden" name="id" value="${e.id}" />
                                        <button type="submit" class="btn btn-danger">Excluir</button>
                                    </form>
                                </td>
                            </tr>
                        </c:forEach>
                        <c:if test="${empty estudantes}">
                            <tr>
                                <td colspan="7" style="text-align:center;color:#999;padding:40px">Nenhum estudante
                                    encontrado.</td>
                            </tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </body>

        </html>