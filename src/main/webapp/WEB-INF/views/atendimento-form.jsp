<%@ page contentType="text/html;charset=UTF-8" %>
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
        .container { max-width: 980px; margin: 40px auto; padding: 0 24px; }
        .layout { display: grid; grid-template-columns: minmax(0, 2fr) minmax(280px, 1fr); gap: 24px; align-items: start; }
        .card { background: white; border-radius: 12px; padding: 36px; box-shadow: 0 2px 12px rgba(0,0,0,0.07); }
        h1 { font-size: 22px; color: #1a237e; margin-bottom: 28px; }
        h2 { font-size: 18px; color: #1a237e; margin-bottom: 18px; }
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
        .timeline { display: grid; gap: 14px; }
        .timeline-item {
            border-left: 4px solid #1a237e;
            background: #f8f9ff;
            border-radius: 8px;
            padding: 14px 14px 14px 16px;
        }
        .timeline-item strong { display: block; color: #1a237e; margin-bottom: 4px; }
        .timeline-meta { font-size: 12px; color: #666; margin-bottom: 8px; }
        .timeline-empty { color: #777; font-size: 14px; }
        @media (max-width: 900px) {
            .layout { grid-template-columns: 1fr; }
        }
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
    <div class="layout">
        <div class="card">
            <h1>${atendimento == null ? (sessionScope.usuarioLogado.tipo == 'ESTUDANTE' ? 'Novo Pedido' : 'Novo Atendimento') : 'Editar Atendimento'}</h1>

            <c:if test="${not empty erro}">
                <div class="erro">${erro}</div>
            </c:if>

            <form method="post" action="${pageContext.request.contextPath}/atendimentos">
                <input type="hidden" name="id" value="${atendimento.id}" />

                <div class="form-group">
                    <label>Assunto</label>
                    <input type="text" name="assunto" value="${not empty atendimento.assunto ? atendimento.assunto : param.assunto}" required />
                </div>

                <div class="form-group">
                    <label>Descricao</label>
                    <textarea name="descricao" required>${not empty atendimento.descricao ? atendimento.descricao : param.descricao}</textarea>
                </div>

                <div class="form-row">
                    <c:choose>
                        <c:when test="${sessionScope.usuarioLogado.tipo == 'ESTUDANTE'}">
                            <div class="form-group">
                                <label>Estudante</label>
                                <input type="text" value="${not empty atendimento.nomeEstudante ? atendimento.nomeEstudante : estudanteLogado.nomeUsuario}" readonly />
                            </div>
                            <div class="form-group">
                                <label>Status</label>
                                <input type="text" value="${not empty atendimento.status ? atendimento.status : 'PENDENTE'}" readonly />
                            </div>
                        </c:when>
                        <c:otherwise>
                            <div class="form-group">
                                <label>Estudante</label>
                                <select name="estudanteId" required>
                                    <option value="">Selecionar...</option>
                                    <c:forEach var="e" items="${estudantes}">
                                        <option value="${e.id}" ${atendimento.estudanteId == e.id || param.estudanteId == e.id.toString() ? 'selected' : ''}>
                                            ${e.nomeUsuario} - ${e.numeroEstudante}
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="form-group">
                                <label>Funcionario</label>
                                <select name="funcionarioId">
                                    <option value="">Sem atribuicao</option>
                                    <c:forEach var="f" items="${funcionarios}">
                                        <option value="${f.id}" ${atendimento.funcionarioId == f.id || param.funcionarioId == f.id.toString() ? 'selected' : ''}>
                                            ${f.nomeUsuario} - ${f.cargo}
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>
                        </c:otherwise>
                    </c:choose>
                </div>

                <div class="form-row">
                    <div class="form-group">
                        <label>Prioridade</label>
                        <select name="prioridade" required>
                            <option value="BAIXA" ${atendimento.prioridade == 'BAIXA' || param.prioridade == 'BAIXA' ? 'selected' : ''}>Baixa</option>
                            <option value="MEDIA" ${atendimento.prioridade == 'MEDIA' || param.prioridade == 'MEDIA' ? 'selected' : ''}>Media</option>
                            <option value="ALTA" ${atendimento.prioridade == 'ALTA' || param.prioridade == 'ALTA' ? 'selected' : ''}>Alta</option>
                        </select>
                    </div>
                    <c:if test="${sessionScope.usuarioLogado.tipo != 'ESTUDANTE'}">
                        <div class="form-group">
                            <label>Status</label>
                            <select name="status" required>
                                <option value="PENDENTE" ${atendimento.status == 'PENDENTE' || param.status == 'PENDENTE' ? 'selected' : ''}>Pendente</option>
                                <option value="EM_ANALISE" ${atendimento.status == 'EM_ANALISE' || param.status == 'EM_ANALISE' ? 'selected' : ''}>Em Analise</option>
                                <option value="EM_ATENDIMENTO" ${atendimento.status == 'EM_ATENDIMENTO' || param.status == 'EM_ATENDIMENTO' ? 'selected' : ''}>Em Atendimento</option>
                                <option value="CONCLUIDO" ${atendimento.status == 'CONCLUIDO' || param.status == 'CONCLUIDO' ? 'selected' : ''}>Concluido</option>
                                <option value="CANCELADO" ${atendimento.status == 'CANCELADO' || param.status == 'CANCELADO' ? 'selected' : ''}>Cancelado</option>
                            </select>
                        </div>
                    </c:if>
                </div>

                <div class="btn-group">
                    <button type="submit" class="btn">Salvar</button>
                    <a href="${pageContext.request.contextPath}/atendimentos" class="btn btn-secondary">Cancelar</a>
                </div>
            </form>
        </div>

        <div class="card">
            <h2>Historico</h2>
            <c:if test="${empty historicos}">
                <div class="timeline-empty">Nenhum registo de historico para este atendimento.</div>
            </c:if>
            <c:if test="${not empty historicos}">
                <div class="timeline">
                    <c:forEach var="h" items="${historicos}">
                        <div class="timeline-item">
                            <strong>${h.acao}</strong>
                            <div class="timeline-meta">${h.nomeUsuario} - ${h.dataRegisto}</div>
                            <div>${h.descricao}</div>
                        </div>
                    </c:forEach>
                </div>
            </c:if>
        </div>
    </div>
</div>
</body>
</html>
