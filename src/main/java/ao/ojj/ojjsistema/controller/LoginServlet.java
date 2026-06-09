package ao.ojj.ojjsistema.controller;

import ao.ojj.ojjsistema.dao.UsuarioDAO;
import ao.ojj.ojjsistema.model.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String email = req.getParameter("email");
        String senha = req.getParameter("senha");

        try {
            UsuarioDAO dao = new UsuarioDAO();
            Usuario usuario = dao.autenticar(email, senha);

            if (usuario != null) {
                HttpSession session = req.getSession();
                session.setAttribute("usuarioLogado", usuario);
                resp.sendRedirect(req.getContextPath() + "/dashboard");
            } else {
                req.setAttribute("erro", "Email ou senha incorretos!");
                req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
            }
        } catch (SQLException e) {
            req.setAttribute("erro", "Erro: " + e.getClass().getName() + " - " + e.getMessage() + (e.getCause() != null ? " | Causa: " + e.getCause().getMessage() : ""));
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
        }
    }
}