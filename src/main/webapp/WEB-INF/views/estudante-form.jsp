<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="pt">
<head>
    <meta charset="UTF-8">
    <title>OJJ - Estudante</title>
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
        .container { max-width: 680px; margin: 40px auto; padding: 0 24px; }
        .card { background: white; border-radius: 12px; padding: 36px; box-shadow: 0 2px 12px rgba(0,0,0,0.07); }
        h1 { font-size: 22px; color: #1a237e; margin-bottom: 28px; }
        .form-group { margin-bottom: 20px; }
        .form-row { display: grid; grid-template-columns: 1fr 1fr; gap: 16px; }
        label { display: block; font-size: 13px; font-weight: 600; color: #444; margin-bottom: 6px; }
        input, select {
            width: 100%; padding: 11px 14px;
            border: 2px solid #e0e0e0; border-radius: 8px;
            font-size: 14px; outline: none; transition: border-color 0.2s;
        }
        input:focus, select:focus { border-color: #1a237e; }
        .divider { border: none; border-top: 2px dashed #e0e0e0; margin: 24px 0; }
        .section-title { font-size: 14px; font-weight: 700; color: #1a237e; margin-bottom: 16px; }
        .btn-group { display: flex; gap: 12px; margin-top: 28px; }
        .btn { padding: 12px 24px; background: #1a237e; color: white; border: none; border-radius: 8px; font-size: 14px; font-weight: 600; cursor: pointer; text-decoration: none; }
        .btn:hover { background: #0d47a1; }
        .btn-secondary { background: #e0e0e0; color: #333; }
        .btn-secondary:hover { background: #bdbdbd; }
        .erro { background: #ffebee; color: #c62828; padding: 12px 16px; border-radius: 8px; margin-bottom: 20px; font-size: 14px; border-left: 4px solid #c62828; }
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
    <div class="card">
        <h1>${estudante == null ? 'Novo Estudante' : (sessionScope.usuarioLogado.tipo == 'ESTUDANTE' ? 'Editar Perfil' : 'Editar Estudante')}</h1>

        <c:if test="${not empty erro}">
            <div class="erro">${erro}</div>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}/estudantes">
            <input type="hidden" name="id" value="${estudante.id}" />

            <c:if test="${estudante == null}">
                <div class="section-title">Dados de Acesso</div>
                <div class="form-row">
                    <div class="form-group">
                        <label>Nome Completo</label>
                        <input type="text" name="nome" value="${param.nome}" required />
                    </div>
                    <div class="form-group">
                        <label>Email</label>
                        <input type="email" name="email" value="${param.email}" required />
                    </div>
                </div>
                <div class="form-group">
                    <label>Senha</label>
                    <input type="password" name="senha" required />
                </div>
                <hr class="divider"/>
                <div class="section-title">Dados Academicos</div>
            </c:if>

            <div class="form-row">
                <div class="form-group">
                    <label>Numero de Estudante</label>
                    <input type="text" name="numeroEstudante" value="${not empty estudante.numeroEstudante ? estudante.numeroEstudante : param.numeroEstudante}" required />
                </div>
                <div class="form-group">
                    <label>Telefone</label>
                    <input type="text" name="telefone" value="${not empty estudante.telefone ? estudante.telefone : param.telefone}" />
                </div>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label>Curso</label>
                    <input type="text" name="curso" value="${not empty estudante.curso ? estudante.curso : param.curso}" required />
                </div>
                <div class="form-group">
                    <label>Ano</label>
                    <select name="ano" required>
                        <option value="">Selecionar...</option>
                        <c:forEach begin="1" end="5" var="i">
                            <option value="${i}" ${estudante.ano == i || param.ano == i.toString() ? 'selected' : ''}>${i}o Ano</option>
                        </c:forEach>
                    </select>
                </div>
            </div>

            <div class="btn-group">
                <button type="submit" class="btn">Salvar</button>
                <a href="${pageContext.request.contextPath}/${sessionScope.usuarioLogado.tipo == 'ESTUDANTE' ? 'estudantes?acao=perfil' : 'estudantes'}" class="btn btn-secondary">Cancelar</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>
