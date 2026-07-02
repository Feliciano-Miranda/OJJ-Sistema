<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="pt">
<head>
    <meta charset="UTF-8">
    <title>OJJ - Funcionarios</title>
    <style>
        * { margin: 0; padding: 0; box-sizing: border-box; }
        body { font-family: 'Segoe UI', sans-serif; background: #f4f6fb; color: #233044; }
        .navbar { background: linear-gradient(90deg, #0f1b4d, #1a237e); color: white; padding: 0 32px; height: 64px; display: flex; align-items: center; justify-content: space-between; }
        .navbar h2 { font-size: 20px; }
        .navbar-links a { color: white; margin-left: 20px; text-decoration: none; font-size: 14px; opacity: 0.9; }
        .container { max-width: 1180px; margin: 32px auto; padding: 0 24px; }
        .hero { background: white; border-radius: 16px; padding: 24px 28px; box-shadow: 0 10px 30px rgba(0,0,0,.06); margin-bottom: 24px; }
        .hero h1 { font-size: 24px; color: #1a237e; margin-bottom: 6px; }
        .hero p { color: #64748b; }
        .card { background: white; border-radius: 16px; padding: 24px; box-shadow: 0 10px 30px rgba(0,0,0,.06); }
        .form-grid { display: grid; grid-template-columns: repeat(2,minmax(0,1fr)); gap: 16px; margin-bottom: 16px; }
        label { display: block; margin-bottom: 6px; font-weight: 600; color: #475569; }
        input { width: 100%; padding: 10px 12px; border: 1px solid #cbd5e1; border-radius: 8px; }
        .btn { display: inline-block; padding: 10px 16px; background: #1a237e; color: white; border: none; border-radius: 8px; text-decoration: none; cursor: pointer; }
        .btn-secondary { background: #64748b; }
        .erro { margin-bottom: 16px; padding: 12px 14px; border-left: 4px solid #dc2626; background: #fee2e2; color: #b91c1c; border-radius: 8px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { padding: 12px 14px; text-align: left; border-bottom: 1px solid #e2e8f0; }
        th { background: #f8fafc; color: #334155; }
    </style>
</head>
<body>
<nav class="navbar">
    <h2>OJJ Sistema</h2>
    <div class="navbar-links">
        <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
        <a href="${pageContext.request.contextPath}/estudantes">Estudantes</a>
        <a href="${pageContext.request.contextPath}/atendimentos">Atendimentos</a>
        <a href="${pageContext.request.contextPath}/funcionarios">Funcionarios</a>
        <a href="${pageContext.request.contextPath}/logout">Sair</a>
    </div>
</nav>
<div class="container">
    <div class="hero">
        <h1>Gestão de funcionários</h1>
        <p>Cadastre novos colaboradores e acompanhe a equipe de atendimento.</p>
    </div>
    <div class="card">
        <c:if test="${not empty erro}"><div class="erro">${erro}</div></c:if>
        <form method="post" action="${pageContext.request.contextPath}/funcionarios">
            <div class="form-grid">
                <div><label>Nome</label><input type="text" name="nome" required></div>
                <div><label>Email</label><input type="email" name="email" required></div>
                <div><label>Senha</label><input type="password" name="senha" required></div>
                <div><label>Cargo</label><input type="text" name="cargo" required></div>
                <div><label>Departamento</label><input type="text" name="departamento" required></div>
            </div>
            <button class="btn" type="submit">Adicionar funcionário</button>
        </form>
        <table>
            <thead><tr><th>Nome</th><th>Email</th><th>Cargo</th><th>Departamento</th></tr></thead>
            <tbody>
            <c:forEach var="f" items="${funcionarios}">
                <tr><td>${f.nomeUsuario}</td><td>${f.emailUsuario}</td><td>${f.cargo}</td><td>${f.departamento}</td></tr>
            </c:forEach>
            <c:if test="${empty funcionarios}"><tr><td colspan="4" style="text-align:center;color:#64748b;padding:20px;">Nenhum funcionário cadastrado.</td></tr></c:if>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>
