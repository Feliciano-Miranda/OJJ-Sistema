<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="ao.ojj.ojjsistema.model.Usuario" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="pt">
<head>
    <meta charset="UTF-8">
    <title>OJJ - Dashboard</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', sans-serif; background: #f0f2f5; }

        .navbar {
            background: #1a237e;
            color: white;
            padding: 0 32px;
            height: 60px;
            display: flex;
            align-items: center;
            justify-content: space-between;
        }
        .navbar h2 { font-size: 20px; letter-spacing: 1px; }
        .navbar-links a {
            color: white;
            text-decoration: none;
            margin-left: 24px;
            font-size: 14px;
            opacity: 0.85;
            transition: opacity 0.2s;
        }
        .navbar-links a:hover { opacity: 1; }

        .container { max-width: 1100px; margin: 40px auto; padding: 0 24px; }
        .welcome { margin-bottom: 32px; }
        .welcome h1 { font-size: 26px; color: #1a237e; }
        .welcome p { color: #666; margin-top: 4px; }

        .erro {
            margin-bottom: 20px;
            padding: 12px 16px;
            background: #ffebee;
            color: #c62828;
            border-left: 4px solid #c62828;
            border-radius: 8px;
        }

        .cards {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(180px, 1fr));
            gap: 20px;
            margin-bottom: 40px;
        }
        .card {
            background: white;
            border-radius: 12px;
            padding: 28px 24px;
            box-shadow: 0 2px 12px rgba(0,0,0,0.07);
            border-left: 5px solid #ccc;
        }
        .card.pendente { border-color: #dd115f; }
        .card.analise { border-color: #2196f3; }
        .card.atendimento { border-color: #8e24aa; }
        .card.concluido { border-color: #4caf50; }
        .card.cancelado { border-color: #f44336; }

        .card h3 { font-size: 14px; color: #888; font-weight: 500; margin-bottom: 8px; }
        .card .numero { font-size: 42px; font-weight: 700; color: #1a237e; }

        .acoes {
            background: white;
            border-radius: 12px;
            padding: 28px 24px;
            box-shadow: 0 2px 12px rgba(0,0,0,0.07);
        }
        .acoes h2 { font-size: 18px; color: #333; margin-bottom: 20px; }
        .acoes-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(180px, 1fr));
            gap: 16px;
        }
        .acao-btn {
            display: block;
            padding: 16px;
            background: #1a237e;
            color: white;
            text-decoration: none;
            border-radius: 10px;
            text-align: center;
            font-weight: 600;
            font-size: 14px;
            transition: background 0.2s;
        }
        .acao-btn:hover { background: #0d47a1; }
        .acao-btn span {
            display: block;
            font-size: 12px;
            margin-bottom: 8px;
            text-transform: uppercase;
            letter-spacing: 1px;
        }
    </style>
</head>
<body>

<%
    Usuario u = (Usuario) session.getAttribute("usuarioLogado");
    if (u == null) response.sendRedirect(request.getContextPath() + "/login");
%>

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
    <c:if test="${not empty erro}">
        <div class="erro">${erro}</div>
    </c:if>

    <div class="welcome">
        <h1>Bem-vindo, <%= u != null ? u.getNome() : "" %>!</h1>
        <p>${dashboardEstudante ? 'Resumo dos seus pedidos' : 'Resumo do sistema de atendimentos'}</p>
    </div>

    <div class="cards">
        <div class="card pendente">
            <h3>Pendentes</h3>
            <div class="numero">${totalPendente}</div>
        </div>
        <div class="card analise">
            <h3>Em Analise</h3>
            <div class="numero">${totalEmAnalise}</div>
        </div>
        <div class="card atendimento">
            <h3>Em Atendimento</h3>
            <div class="numero">${totalEmAtendimento}</div>
        </div>
        <div class="card concluido">
            <h3>Concluidos</h3>
            <div class="numero">${totalConcluido}</div>
        </div>
        <div class="card cancelado">
            <h3>Cancelados</h3>
            <div class="numero">${totalCancelado}</div>
        </div>
    </div>

    <div class="acoes">
        <h2>Acoes Rapidas</h2>
        <div class="acoes-grid">
            <c:choose>
                <c:when test="${dashboardEstudante}">
                    <a href="${pageContext.request.contextPath}/atendimentos" class="acao-btn">
                        <span>Lista</span> Meus Pedidos
                    </a>
                    <a href="${pageContext.request.contextPath}/atendimentos?acao=novo" class="acao-btn">
                        <span>Novo</span> Solicitar Atendimento
                    </a>
                    <a href="${pageContext.request.contextPath}/estudantes?acao=perfil" class="acao-btn">
                        <span>Perfil</span> Meus Dados
                    </a>
                </c:when>
                <c:otherwise>
                    <a href="${pageContext.request.contextPath}/estudantes" class="acao-btn">
                        <span>Lista</span> Estudantes
                    </a>
                    <a href="${pageContext.request.contextPath}/estudantes?acao=novo" class="acao-btn">
                        <span>Novo</span> Novo Estudante
                    </a>
                    <a href="${pageContext.request.contextPath}/atendimentos" class="acao-btn">
                        <span>Lista</span> Atendimentos
                    </a>
                    <a href="${pageContext.request.contextPath}/atendimentos?acao=novo" class="acao-btn">
                        <span>Novo</span> Novo Atendimento
                    </a>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</div>
</body>
</html>
