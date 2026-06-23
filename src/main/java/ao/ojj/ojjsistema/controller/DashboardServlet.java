package ao.ojj.ojjsistema.controller;

import ao.ojj.ojjsistema.dao.AtendimentoDAO;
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

        if (req.getSession().getAttribute("usuarioLogado") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        AtendimentoDAO atendimentoDAO = new AtendimentoDAO();

        try {
            req.setAttribute("totalPendente", atendimentoDAO.contarPorStatus("PENDENTE"));
            req.setAttribute("totalEmAnalise", atendimentoDAO.contarPorStatus("EM_ANALISE"));
            req.setAttribute("totalEmAtendimento", atendimentoDAO.contarPorStatus("EM_ATENDIMENTO"));
            req.setAttribute("totalConcluido", atendimentoDAO.contarPorStatus("CONCLUIDO"));
            req.setAttribute("totalCancelado", atendimentoDAO.contarPorStatus("CANCELADO"));
        } catch (SQLException e) {
            req.setAttribute("erro", "Nao foi possivel carregar os indicadores do dashboard.");
        }

        req.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(req, resp);
    }
}
