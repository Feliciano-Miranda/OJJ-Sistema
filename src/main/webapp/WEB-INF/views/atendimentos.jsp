<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="pt">
<head>
    <meta charset="UTF-8">
    <title>OJJ - Atendimentos</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', sans-serif; background: #f0f2f5; }
        .navbar {
            background: #1a237e; color: white;
            padding: 0 32px; height: 60px;
            display: flex; align-items: center; justify-content: space-between;
        }
        .navbar h2 { font-size: 20px; }
        .navbar-links a { color: white; text-decoration: none; margin-left: 24px; font-size: 14px; }
        .container { max-width: 1200px; margin: 40px auto; padding: 0 24px; }
        .header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 24px; }
        .header h1 { font-size: 24px; color: #1a237e; }
        .btn { padding: 10px 20px; background: #1a237e; color: white; border: none; border-radius: 8px; text-decoration: none; font-size: 28px; font-weight: 600; cursor: pointer; display: inline-block; }
        .btn:hover { background: #0d47a1; }
        .btn-sm { padding: 6px 12px; font-size: 12px; }
        .btn-success { background: #4caf50; }
        .btn-success:hover { background: #388e3c; }
        .btn-danger { background: #f44336; }
        table { width: 100%; background: white; border-radius: 12px; box-shadow: 0 2px 12px rgba(0,0,0,0.07); border-collapse: collapse; }
        th { background: #1a237e; color: white; padding: 14px 16px; text-align: left; font-size: 13px; }
        td { padding: 12px 16px; border-bottom: 1px solid #f0f0f0; font-size: 13px; color: #333; }
        tr:last-child td { border-bottom: none; }
        tr:hover td { background: #f5f7ff; }
        .badge {
            padding: 4px 10px; border-radius: 20px;
            font-size: 11px; font-weight: 700; display: inline-block;
        }
        .badge-pendente { background: #fff3e0; color: #e65100; }
        .badge-analise { background: #e3f2fd; color: #1565c0; }
        .badge-atendimento { background: #f3e5f5; color: #6a1b9a; }
        .badge-concluido { background: #e8f5e9; color: #2e7d32; }
        .badge-cancelado { background: #ffebee; color: #c62828; }
        .prioridade-alta { color: #f44336; font-weight: 700; }
        .prioridade-media { color: #ff9800; font-weight: 600; }
        .prioridade-baixa { color: #4caf50; }
        .acoes { display: flex; gap: 6px; flex-wrap: wrap; }
    </style>
</head>
<body>
<nav class="navbar">
    <h2>OJJ Sistema</h2>
    <div class="navbar-links">
        <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
        <c:choose>
            <c:when test="${sessionScope.usuarioLogado.tipo == 'ESTUDANTE'}">
                <a href="${pageContext.request.contextPath}/atendimentos">Meus Pedidos</a>
                <a href="${pageContext.request.contextPath}/estudantes?acao=perfil">Meu Perfil</a>
            </c:when>
            <c:otherwise>
                <a href="${pageContext.request.contextPath}/estudantes">Estudantes</a>
                <a href="${pageContext.request.contextPath}/atendimentos">Atendimentos</a>
                <c:if test="${sessionScope.usuarioLogado.tipo == 'ADMIN'}">
                    <a href="${pageContext.request.contextPath}/funcionarios">Funcionarios</a>
                </c:if>
            </c:otherwise>
        </c:choose>
        <a href="${pageContext.request.contextPath}/logout">Sair</a>
    </div>
</nav>

<div class="container">
    <div class="header">
        <h1>${sessionScope.usuarioLogado.tipo == 'ESTUDANTE' ? 'Meus Pedidos' : 'Atendimentos'}</h1>
        <a href="${pageContext.request.contextPath}/atendimentos?acao=novo" class="btn">
            ${sessionScope.usuarioLogado.tipo == 'ESTUDANTE' ? '+ Novo Pedido' : '+ Novo Atendimento'}
        </a>
    </div>

    <table>
        <thead>
        <tr>
            <th>#</th>
            <th>Assunto</th>
            <th>Estudante</th>
            <th>Funcionario</th>
            <th>Prioridade</th>
            <th>Status</th>
            <th>Data</th>
            <th>Acoes</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="a" items="${atendimentos}">
            <tr>
                <td>${a.id}</td>
                <td>${a.assunto}</td>
                <td>${a.nomeEstudante}</td>
                <td>${a.nomeFuncionario != null ? a.nomeFuncionario : '-'}</td>
                <td>
                    <span class="prioridade-${a.prioridade.toLowerCase()}">${a.prioridade}</span>
                </td>
                <td>
                    <c:choose>
                        <c:when test="${a.status == 'PENDENTE'}">
                            <span class="badge badge-pendente">Pendente</span>
                        </c:when>
                        <c:when test="${a.status == 'EM_ANALISE'}">
                            <span class="badge badge-analise">Em Analise</span>
                        </c:when>
                        <c:when test="${a.status == 'EM_ATENDIMENTO'}">
                            <span class="badge badge-atendimento">Em Atendimento</span>
                        </c:when>
                        <c:when test="${a.status == 'CONCLUIDO'}">
                            <span class="badge badge-concluido">Concluido</span>
                        </c:when>
                        <c:when test="${a.status == 'CANCELADO'}">
                            <span class="badge badge-cancelado">Cancelado</span>
                        </c:when>
                    </c:choose>
                </td>
                <td>${a.dataAbertura}</td>
                <td class="acoes">
                    <a href="${pageContext.request.contextPath}/atendimentos?acao=editar&id=${a.id}" class="btn btn-sm">Editar</a>
                    <c:if test="${sessionScope.usuarioLogado.tipo != 'ESTUDANTE'}">
                        <form method="post" action="${pageContext.request.contextPath}/atendimentos" style="display:inline">
                            <input type="hidden" name="acao" value="status" />
                            <input type="hidden" name="id" value="${a.id}" />
                            <input type="hidden" name="status" value="CONCLUIDO" />
                            <button type="submit" class="btn btn-sm btn-success">OK</button>
                        </form>
                        <form method="post" action="${pageContext.request.contextPath}/atendimentos" style="display:inline">
                            <input type="hidden" name="acao" value="status" />
                            <input type="hidden" name="id" value="${a.id}" />
                            <input type="hidden" name="status" value="CANCELADO" />
                            <button type="submit" class="btn btn-sm btn-danger">X</button>
                        </form>
                    </c:if>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty atendimentos}">
            <tr><td colspan="8" style="text-align:center;color:#999;padding:40px">Nenhum atendimento encontrado.</td></tr>
        </c:if>
        </tbody>
    </table>
</div>
</body>
</html>
