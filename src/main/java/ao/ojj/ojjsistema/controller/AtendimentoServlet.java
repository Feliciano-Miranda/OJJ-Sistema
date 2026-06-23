package ao.ojj.ojjsistema.controller;

import ao.ojj.ojjsistema.dao.AtendimentoDAO;
import ao.ojj.ojjsistema.dao.EstudanteDAO;
import ao.ojj.ojjsistema.dao.FuncionarioDAO;
import ao.ojj.ojjsistema.dao.HistoricoDAO;
import ao.ojj.ojjsistema.model.Atendimento;
import ao.ojj.ojjsistema.model.Historico;
import ao.ojj.ojjsistema.model.Usuario;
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

        if (req.getSession().getAttribute("usuarioLogado") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String acao = req.getParameter("acao");
        AtendimentoDAO dao = new AtendimentoDAO();

        try {
            if ("novo".equals(acao)) {
                req.setAttribute("estudantes", new EstudanteDAO().listar());
                req.setAttribute("funcionarios", new FuncionarioDAO().listar());
                req.getRequestDispatcher("/WEB-INF/views/atendimento-form.jsp").forward(req, resp);
            } else if ("editar".equals(acao)) {
                int id = Integer.parseInt(req.getParameter("id"));
                req.setAttribute("atendimento", dao.buscarPorId(id));
                req.setAttribute("estudantes", new EstudanteDAO().listar());
                req.setAttribute("funcionarios", new FuncionarioDAO().listar());
                req.setAttribute("historicos", new HistoricoDAO().listarPorAtendimento(id));
                req.getRequestDispatcher("/WEB-INF/views/atendimento-form.jsp").forward(req, resp);
            } else if ("status".equals(acao)) {
                int id = Integer.parseInt(req.getParameter("id"));
                String status = req.getParameter("status");
                dao.atualizarStatus(id, status);
                registrarHistorico(req, id, "ALTERACAO_DE_STATUS", "Estado alterado para " + status + ".");
                resp.sendRedirect(req.getContextPath() + "/atendimentos");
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

        AtendimentoDAO dao = new AtendimentoDAO();

        try {
            String idStr = req.getParameter("id");
            Atendimento a = new Atendimento();
            a.setAssunto(req.getParameter("assunto"));
            a.setDescricao(req.getParameter("descricao"));
            a.setStatus(req.getParameter("status"));
            a.setPrioridade(req.getParameter("prioridade"));
            a.setEstudanteId(Integer.parseInt(req.getParameter("estudanteId")));
            a.setFuncionarioId(Integer.parseInt(req.getParameter("funcionarioId")));

            if (idStr != null && !idStr.isEmpty()) {
                a.setId(Integer.parseInt(idStr));
                dao.atualizar(a);
                registrarHistorico(req, a.getId(), "ATUALIZACAO", "Atendimento actualizado: " + a.getAssunto() + ".");
            } else {
                int atendimentoId = dao.inserir(a);
                registrarHistorico(req, atendimentoId, "CRIACAO", "Atendimento criado: " + a.getAssunto() + ".");
            }
            resp.sendRedirect(req.getContextPath() + "/atendimentos");
        } catch (SQLException e) {
            req.setAttribute("erro", "Erro: " + e.getMessage());
            try {
                preencherDadosFormulario(req);
            } catch (SQLException sqlException) {
                req.setAttribute("erro", "Nao foi possivel recarregar os dados do formulario.");
            }
            preencherAtendimentoComFormulario(req);
            req.getRequestDispatcher("/WEB-INF/views/atendimento-form.jsp").forward(req, resp);
        } catch (NumberFormatException e) {
            req.setAttribute("erro", "Preencha os campos numericos corretamente.");
            try {
                preencherDadosFormulario(req);
            } catch (SQLException sqlException) {
                req.setAttribute("erro", "Nao foi possivel recarregar os dados do formulario.");
            }
            preencherAtendimentoComFormulario(req);
            req.getRequestDispatcher("/WEB-INF/views/atendimento-form.jsp").forward(req, resp);
        }
    }

    private void preencherDadosFormulario(HttpServletRequest req) throws SQLException {
        req.setAttribute("estudantes", new EstudanteDAO().listar());
        req.setAttribute("funcionarios", new FuncionarioDAO().listar());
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
