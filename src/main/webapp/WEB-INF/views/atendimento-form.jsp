<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="pt">
<head>
    <meta charset="UTF-8">
    <title>OJJ - Atendimento</title>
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
        .container { max-width: 720px; margin: 40px auto; padding: 0 24px; }
        .card { background: white; border-radius: 12px; padding: 36px; box-shadow: 0 2px 12px rgba(0,0,0,0.07); }
        h1 { font-size: 22px; color: #1a237e; margin-bottom: 28px; }
        .form-group { margin-bottom: 20px; }
        .form-row { display: grid; grid-template-columns: 1fr 1fr; gap: 16px; }
        label { display: block; font-size: 13px; font-weight: 600; color: #444; margin-bottom: 6px; }
        input, select, textarea {
            width: 100%; padding: 11px 14px;
            border: 2px solid #e0e0e0; border-radius: 8px;
            font-size: 14px; outline: none; transition: border-color 0.2s;
            font-family: inherit;
        }
        input:focus, select:focus, textarea:focus { border-color: #1a237e; }
        textarea { resize: vertical; min-height: 100px; }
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
        <a href="${pageContext.request.contextPath}/estudantes">Estudantes</a>
        <a href="${pageContext.request.contextPath}/atendimentos">Atendimentos</a>
        <a href="${pageContext.request.contextPath}/logout">Sair</a>
    </div>
</nav>

<div class="container">
    <div class="card">
        <h1>${atendimento == null ? 'Novo Atendimento' : 'Editar Atendimento'}</h1>

        <c:if test="${not empty erro}">
            <div class="erro">${erro}</div>
        </c:if>

        <form method="post" action="${pageContext.request.contextPath}/atendimentos">
            <input type="hidden" name="id" value="${atendimento.id}" />

            <div class="form-group">
                <label>Assunto</label>
                <input type="text" name="assunto" value="${atendimento.assunto}" required />
            </div>

            <div class="form-group">
                <label>Descrição</label>
                <textarea name="descricao" required>${atendimento.descricao}</textarea>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label>Estudante</label>
                    <select name="estudanteId" required>
                        <option value="">Selecionar...</option>
                        <c:forEach var="e" items="${estudantes}">
                            <option value="${e.id}" ${atendimento.estudanteId == e.id ? 'selected' : ''}>
                                    ${e.nomeUsuario} - ${e.numeroEstudante}
                            </option>
                        </c:forEach>
                    </select>
                </div>
                <div class="form-group">
                    <label>Funcionário</label>
                    <select name="funcionarioId" required>
                        <option value="">Selecionar...</option>
                        <c:forEach var="f" items="${funcionarios}">
                            <option value="${f.id}" ${atendimento.funcionarioId == f.id ? 'selected' : ''}>
                                    ${f.nomeUsuario} - ${f.cargo}
                            </option>
                        </c:forEach>
                    </select>
                </div>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label>Prioridade</label>
                    <select name="prioridade" required>
                        <option value="BAIXA"  ${atendimento.prioridade == 'BAIXA'  ? 'selected' : ''}>Baixa</option>
                        <option value="MEDIA"  ${atendimento.prioridade == 'MEDIA'  ? 'selected' : ''}>Média</option>
                        <option value="ALTA"   ${atendimento.prioridade == 'ALTA'   ? 'selected' : ''}>Alta</option>
                    </select>
                </div>
                <div class="form-group">
                    <label>Status</label>
                    <select name="status" required>
                        <option value="PENDENTE"       ${atendimento.status == 'PENDENTE'       ? 'selected' : ''}>Pendente</option>
                        <option value="EM_ANALISE"     ${atendimento.status == 'EM_ANALISE'     ? 'selected' : ''}>Em Análise</option>
                        <option value="EM_ATENDIMENTO" ${atendimento.status == 'EM_ATENDIMENTO' ? 'selected' : ''}>Em Atendimento</option>
                        <option value="CONCLUIDO"      ${atendimento.status == 'CONCLUIDO'      ? 'selected' : ''}>Concluído</option>
                        <option value="CANCELADO"      ${atendimento.status == 'CANCELADO'      ? 'selected' : ''}>Cancelado</option>
                    </select>
                </div>
            </div>

            <div class="btn-group">
                <button type="submit" class="btn">Salvar</button>
                <a href="${pageContext.request.contextPath}/atendimentos" class="btn btn-secondary">Cancelar</a>
            </div>
        </form>
    </div>
</div>
</body>
</html>