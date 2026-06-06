package ao.ojj.ojjsistema.controller;

import ao.ojj.ojjsistema.dao.AtendimentoDAO;
import ao.ojj.ojjsistema.dao.EstudanteDAO;
import ao.ojj.ojjsistema.dao.FuncionarioDAO;
import ao.ojj.ojjsistema.model.Atendimento;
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
                req.getRequestDispatcher("/WEB-INF/views/atendimento-form.jsp").forward(req, resp);
            } else if ("status".equals(acao)) {
                int id = Integer.parseInt(req.getParameter("id"));
                String status = req.getParameter("status");
                dao.atualizarStatus(id, status);
                resp.sendRedirect(req.getContextPath() + "/atendimentos");
            } else {
                req.setAttribute("atendimentos", dao.listar());
                req.getRequestDispatcher("/WEB-INF/views/atendimentos.jsp").forward(req, resp);
            }
        } catch (SQLException e) {
            req.setAttribute("erro", "Erro: " + e.getMessage());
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
            } else {
                dao.inserir(a);
            }
            resp.sendRedirect(req.getContextPath() + "/atendimentos");
        } catch (SQLException e) {
            req.setAttribute("erro", "Erro: " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/atendimento-form.jsp").forward(req, resp);
        }
    }
}