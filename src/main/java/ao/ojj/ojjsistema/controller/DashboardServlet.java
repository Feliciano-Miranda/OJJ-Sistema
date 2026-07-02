package ao.ojj.ojjsistema.controller;

import ao.ojj.ojjsistema.dao.AtendimentoDAO;
import ao.ojj.ojjsistema.model.Usuario;
import ao.ojj.ojjsistema.util.PermissoesUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        Usuario usuario = (Usuario) req.getSession().getAttribute("usuarioLogado");
        if (usuario == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        AtendimentoDAO atendimentoDAO = new AtendimentoDAO();

        try {
            if (PermissoesUtil.isEstudante(usuario)) {
                req.setAttribute("dashboardEstudante", true);
                req.setAttribute("totalPendente", atendimentoDAO.contarPorStatusEUsuarioEstudante("PENDENTE", usuario.getId()));
                req.setAttribute("totalEmAnalise", atendimentoDAO.contarPorStatusEUsuarioEstudante("EM_ANALISE", usuario.getId()));
                req.setAttribute("totalEmAtendimento", atendimentoDAO.contarPorStatusEUsuarioEstudante("EM_ATENDIMENTO", usuario.getId()));
                req.setAttribute("totalConcluido", atendimentoDAO.contarPorStatusEUsuarioEstudante("CONCLUIDO", usuario.getId()));
                req.setAttribute("totalCancelado", atendimentoDAO.contarPorStatusEUsuarioEstudante("CANCELADO", usuario.getId()));
            } else {
                req.setAttribute("dashboardEstudante", false);
                req.setAttribute("totalPendente", atendimentoDAO.contarPorStatus("PENDENTE"));
                req.setAttribute("totalEmAnalise", atendimentoDAO.contarPorStatus("EM_ANALISE"));
                req.setAttribute("totalEmAtendimento", atendimentoDAO.contarPorStatus("EM_ATENDIMENTO"));
                req.setAttribute("totalConcluido", atendimentoDAO.contarPorStatus("CONCLUIDO"));
                req.setAttribute("totalCancelado", atendimentoDAO.contarPorStatus("CANCELADO"));
            }
        } catch (SQLException e) {
            req.setAttribute("erro", "Nao foi possivel carregar os indicadores do dashboard.");
        }

        req.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(req, resp);
    }
}
