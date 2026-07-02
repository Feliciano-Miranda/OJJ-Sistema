package ao.ojj.ojjsistema.controller;

import ao.ojj.ojjsistema.dao.AtendimentoDAO;
import ao.ojj.ojjsistema.dao.EstudanteDAO;
import ao.ojj.ojjsistema.dao.FuncionarioDAO;
import ao.ojj.ojjsistema.dao.HistoricoDAO;
import ao.ojj.ojjsistema.model.Atendimento;
import ao.ojj.ojjsistema.model.Estudante;
import ao.ojj.ojjsistema.model.Historico;
import ao.ojj.ojjsistema.model.Usuario;
import ao.ojj.ojjsistema.util.PermissoesUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/atendimentos")
public class AtendimentoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Usuario usuarioLogado = (Usuario) req.getSession().getAttribute("usuarioLogado");
        if (usuarioLogado == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String acao = req.getParameter("acao");
        AtendimentoDAO dao = new AtendimentoDAO();

        try {
            if (PermissoesUtil.isEstudante(usuarioLogado)) {
                prepararFluxoEstudante(req, resp, acao, dao, usuarioLogado);
            } else if ("novo".equals(acao)) {
                preencherDadosFormulario(req);
                req.getRequestDispatcher("/WEB-INF/views/atendimento-form.jsp").forward(req, resp);
            } else if ("editar".equals(acao)) {
                int id = Integer.parseInt(req.getParameter("id"));
                req.setAttribute("atendimento", dao.buscarPorId(id));
                preencherDadosFormulario(req);
                req.setAttribute("historicos", new HistoricoDAO().listarPorAtendimento(id));
                req.getRequestDispatcher("/WEB-INF/views/atendimento-form.jsp").forward(req, resp);
            } else if ("status".equals(acao)) {
                resp.sendError(HttpServletResponse.SC_METHOD_NOT_ALLOWED, "Use POST para alterar o status.");
            } else {
                req.setAttribute("atendimentos", dao.listar());
                req.getRequestDispatcher("/WEB-INF/views/atendimentos.jsp").forward(req, resp);
            }
        } catch (SQLException e) {
            req.setAttribute("erro", "Erro: " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/atendimentos.jsp").forward(req, resp);
        } catch (NumberFormatException e) {
            req.setAttribute("erro", "Parametro invalido na requisicao.");
            req.getRequestDispatcher("/WEB-INF/views/atendimentos.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Usuario usuarioLogado = (Usuario) req.getSession().getAttribute("usuarioLogado");
        if (usuarioLogado == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        AtendimentoDAO dao = new AtendimentoDAO();

        try {
            if ("status".equals(req.getParameter("acao"))) {
                if (!PermissoesUtil.podeGerenciarAtendimentos(usuarioLogado)) {
                    resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Acesso restrito.");
                    return;
                }

                int id = Integer.parseInt(req.getParameter("id"));
                String status = req.getParameter("status");
                dao.atualizarStatus(id, status);
                registrarHistorico(req, id, "ALTERACAO_DE_STATUS", "Estado alterado para " + status + ".");
                resp.sendRedirect(req.getContextPath() + "/atendimentos");
                return;
            }

            String idStr = req.getParameter("id");
            Atendimento a = criarAtendimentoDoFormulario(req, usuarioLogado);

            if (idStr != null && !idStr.isEmpty()) {
                a.setId(Integer.parseInt(idStr));
                if (PermissoesUtil.isEstudante(usuarioLogado)) {
                    Atendimento existente = dao.buscarPorIdEUsuarioEstudante(a.getId(), usuarioLogado.getId());
                    if (existente == null) {
                        resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Acesso restrito.");
                        return;
                    }
                    a.setStatus(existente.getStatus());
                    a.setFuncionarioId(existente.getFuncionarioId());
                }
                dao.atualizar(a);
                registrarHistorico(req, a.getId(), "ATUALIZACAO", "Atendimento actualizado: " + a.getAssunto() + ".");
            } else {
                int atendimentoId = dao.inserir(a);
                registrarHistorico(req, atendimentoId, "CRIACAO", "Atendimento criado: " + a.getAssunto() + ".");
            }
            resp.sendRedirect(req.getContextPath() + "/atendimentos");
        } catch (SQLException e) {
            req.setAttribute("erro", "Erro: " + e.getMessage());
            if (PermissoesUtil.isEstudante(usuarioLogado)) {
                req.setAttribute("usuarioEstudante", true);
            } else {
                try {
                    preencherDadosFormulario(req);
                } catch (SQLException sqlException) {
                    req.setAttribute("erro", "Nao foi possivel recarregar os dados do formulario.");
                }
            }
            preencherAtendimentoComFormulario(req);
            req.getRequestDispatcher("/WEB-INF/views/atendimento-form.jsp").forward(req, resp);
        } catch (NumberFormatException e) {
            req.setAttribute("erro", "Preencha os campos numericos corretamente.");
            if (PermissoesUtil.isEstudante(usuarioLogado)) {
                req.setAttribute("usuarioEstudante", true);
            } else {
                try {
                    preencherDadosFormulario(req);
                } catch (SQLException sqlException) {
                    req.setAttribute("erro", "Nao foi possivel recarregar os dados do formulario.");
                }
            }
            preencherAtendimentoComFormulario(req);
            req.getRequestDispatcher("/WEB-INF/views/atendimento-form.jsp").forward(req, resp);
        }
    }

    private void preencherDadosFormulario(HttpServletRequest req) throws SQLException {
        req.setAttribute("estudantes", new EstudanteDAO().listar());
        req.setAttribute("funcionarios", new FuncionarioDAO().listar());
    }

    private void prepararFluxoEstudante(HttpServletRequest req, HttpServletResponse resp, String acao,
                                        AtendimentoDAO dao, Usuario usuarioLogado)
            throws SQLException, ServletException, IOException {
        req.setAttribute("usuarioEstudante", true);

        if ("novo".equals(acao)) {
            Estudante estudante = new EstudanteDAO().buscarPorUsuarioId(usuarioLogado.getId());
            if (estudante == null) {
                resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Nao existe cadastro de estudante associado a esta conta.");
                return;
            }
            req.setAttribute("estudanteLogado", estudante);
            req.getRequestDispatcher("/WEB-INF/views/atendimento-form.jsp").forward(req, resp);
        } else if ("editar".equals(acao)) {
            int id = Integer.parseInt(req.getParameter("id"));
            Atendimento atendimento = dao.buscarPorIdEUsuarioEstudante(id, usuarioLogado.getId());
            if (atendimento == null) {
                resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Acesso restrito.");
                return;
            }
            req.setAttribute("atendimento", atendimento);
            req.setAttribute("historicos", new HistoricoDAO().listarPorAtendimento(id));
            req.getRequestDispatcher("/WEB-INF/views/atendimento-form.jsp").forward(req, resp);
        } else {
            req.setAttribute("atendimentos", dao.listarPorUsuarioEstudante(usuarioLogado.getId()));
            req.getRequestDispatcher("/WEB-INF/views/atendimentos.jsp").forward(req, resp);
        }
    }

    private Atendimento criarAtendimentoDoFormulario(HttpServletRequest req, Usuario usuarioLogado) throws SQLException {
        Atendimento a = new Atendimento();
        a.setAssunto(req.getParameter("assunto"));
        a.setDescricao(req.getParameter("descricao"));
        a.setPrioridade(req.getParameter("prioridade"));

        if (PermissoesUtil.isEstudante(usuarioLogado)) {
            Estudante estudante = new EstudanteDAO().buscarPorUsuarioId(usuarioLogado.getId());
            if (estudante == null) {
                throw new SQLException("Nao existe cadastro de estudante associado a esta conta.");
            }
            a.setStatus("PENDENTE");
            a.setEstudanteId(estudante.getId());
            a.setFuncionarioId(0);
        } else {
            a.setStatus(req.getParameter("status"));
            a.setEstudanteId(Integer.parseInt(req.getParameter("estudanteId")));
            a.setFuncionarioId(parseOpcional(req.getParameter("funcionarioId")));
        }

        return a;
    }

    private int parseOpcional(String valor) {
        if (valor == null || valor.isBlank()) {
            return 0;
        }
        return Integer.parseInt(valor);
    }

    private void preencherAtendimentoComFormulario(HttpServletRequest req) {
        Atendimento atendimento = new Atendimento();

        String id = req.getParameter("id");
        if (id != null && !id.isBlank()) {
            try {
                atendimento.setId(Integer.parseInt(id));
            } catch (NumberFormatException ignored) {
                // Mantem o valor padrao quando o ID vier invalido.
            }
        }

        atendimento.setAssunto(req.getParameter("assunto"));
        atendimento.setDescricao(req.getParameter("descricao"));
        atendimento.setStatus(req.getParameter("status"));
        atendimento.setPrioridade(req.getParameter("prioridade"));

        String estudanteId = req.getParameter("estudanteId");
        if (estudanteId != null && !estudanteId.isBlank()) {
            try {
                atendimento.setEstudanteId(Integer.parseInt(estudanteId));
            } catch (NumberFormatException ignored) {
                // Mantem o valor padrao quando o estudante vier invalido.
            }
        }

        String funcionarioId = req.getParameter("funcionarioId");
        if (funcionarioId != null && !funcionarioId.isBlank()) {
            try {
                atendimento.setFuncionarioId(Integer.parseInt(funcionarioId));
            } catch (NumberFormatException ignored) {
                // Mantem o valor padrao quando o funcionario vier invalido.
            }
        }

        req.setAttribute("atendimento", atendimento);
    }

    private void registrarHistorico(HttpServletRequest req, int atendimentoId, String acao, String descricao) throws SQLException {
        Usuario usuario = (Usuario) req.getSession().getAttribute("usuarioLogado");
        if (usuario == null) {
            return;
        }

        Historico historico = new Historico();
        historico.setAcao(acao);
        historico.setDescricao(descricao);
        historico.setAtendimentoId(atendimentoId);
        historico.setUsuarioId(usuario.getId());

        new HistoricoDAO().inserir(historico);
    }
}
