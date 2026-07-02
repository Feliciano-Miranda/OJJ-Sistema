package ao.ojj.ojjsistema.controller;

import ao.ojj.ojjsistema.dao.FuncionarioDAO;
import ao.ojj.ojjsistema.dao.UsuarioDAO;
import ao.ojj.ojjsistema.model.Funcionario;
import ao.ojj.ojjsistema.model.Usuario;
import ao.ojj.ojjsistema.util.PermissoesUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/funcionarios")
public class FuncionarioServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (req.getSession().getAttribute("usuarioLogado") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        Usuario usuarioLogado = (Usuario) req.getSession().getAttribute("usuarioLogado");
        if (!PermissoesUtil.podeAdicionarFuncionario(usuarioLogado)) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Acesso restrito.");
            return;
        }

        try {
            req.setAttribute("funcionarios", new FuncionarioDAO().listar());
            req.getRequestDispatcher("/WEB-INF/views/funcionarios.jsp").forward(req, resp);
        } catch (SQLException e) {
            req.setAttribute("erro", "Erro ao carregar funcionarios: " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/funcionarios.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Usuario usuarioLogado = (Usuario) req.getSession().getAttribute("usuarioLogado");
        if (!PermissoesUtil.podeAdicionarFuncionario(usuarioLogado)) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Acesso restrito.");
            return;
        }

        try {
            UsuarioDAO usuarioDAO = new UsuarioDAO();
            Usuario usuario = new Usuario();
            usuario.setNome(req.getParameter("nome"));
            usuario.setEmail(req.getParameter("email"));
            usuario.setSenha(req.getParameter("senha"));
            usuario.setTipo("FUNCIONARIO");
            int usuarioId = usuarioDAO.inserir(usuario);

            Funcionario funcionario = new Funcionario();
            funcionario.setCargo(req.getParameter("cargo"));
            funcionario.setDepartamento(req.getParameter("departamento"));
            funcionario.setUsuarioId(usuarioId);
            new FuncionarioDAO().inserir(funcionario);

            resp.sendRedirect(req.getContextPath() + "/funcionarios");
        } catch (SQLException e) {
            req.setAttribute("erro", "Erro ao criar funcionario: " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/funcionarios.jsp").forward(req, resp);
        }
    }
}
