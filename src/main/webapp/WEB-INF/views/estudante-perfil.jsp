<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="pt">
<head>
    <meta charset="UTF-8">
    <title>OJJ - Perfil do Estudante</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', sans-serif; background: #f4f6fb; color: #233044; }
        .navbar { background: linear-gradient(90deg, #0f1b4d, #1a237e); color: white; padding: 0 32px; height: 64px; display: flex; align-items: center; justify-content: space-between; }
        .navbar h2 { font-size: 20px; }
        .navbar-links a { color: white; margin-left: 20px; text-decoration: none; font-size: 14px; opacity: 0.9; }
        .container { max-width: 900px; margin: 32px auto; padding: 0 24px; }
        .card { background: white; border-radius: 16px; padding: 24px; box-shadow: 0 10px 30px rgba(0,0,0,.06); }
        .hero { margin-bottom: 16px; }
        .hero h1 { font-size: 24px; color: #1a237e; margin-bottom: 6px; }
        .hero p { color: #64748b; }
        .grid { display: grid; grid-template-columns: repeat(2, minmax(0, 1fr)); gap: 16px; margin-top: 16px; }
        .field { padding: 12px 14px; background: #f8fafc; border-radius: 10px; }
        .field strong { display: block; color: #475569; margin-bottom: 4px; }
        .btn { display: inline-block; margin-top: 20px; padding: 10px 16px; background: #1a237e; color: white; text-decoration: none; border-radius: 8px; }
    </style>
</head>
<body>
<nav class="navbar">
    <h2>OJJ Sistema</h2>
    <div class="navbar-links">
        <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/atendimentos">Meus Pedidos</a>
        <a href="${pageContext.request.contextPath}/estudantes?acao=perfil">Meu Perfil</a>
        <a href="${pageContext.request.contextPath}/logout">Sair</a>
    </div>
</nav>
<div class="container">
    <div class="card">
        <div class="hero">
            <h1>Perfil do estudante</h1>
            <p>Consulte os seus dados e mantenha o cadastro atualizado.</p>
        </div>
        <c:if test="${not empty estudante}">
            <div class="grid">
                <div class="field"><strong>Nome</strong>${estudante.nomeUsuario}</div>
                <div class="field"><strong>Número</strong>${estudante.numeroEstudante}</div>
                <div class="field"><strong>Curso</strong>${estudante.curso}</div>
                <div class="field"><strong>Ano</strong>${estudante.ano}º</div>
                <div class="field"><strong>Telefone</strong>${estudante.telefone}</div>
            </div>
            <a href="${pageContext.request.contextPath}/estudantes?acao=editar" class="btn">Editar perfil</a>
        </c:if>
        <c:if test="${empty estudante}">
            <p style="color:#64748b;">Ainda não existe um cadastro de estudante associado à sua conta.</p>
        </c:if>
    </div>
</div>
</body>
</html>
