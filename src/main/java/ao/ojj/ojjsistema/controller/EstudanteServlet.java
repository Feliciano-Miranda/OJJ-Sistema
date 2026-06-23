package ao.ojj.ojjsistema.controller;

import ao.ojj.ojjsistema.dao.EstudanteDAO;
import ao.ojj.ojjsistema.dao.UsuarioDAO;
import ao.ojj.ojjsistema.model.Estudante;
import ao.ojj.ojjsistema.model.Usuario;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/estudantes")
public class EstudanteServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        if (req.getSession().getAttribute("usuarioLogado") == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String acao = req.getParameter("acao");
        EstudanteDAO dao = new EstudanteDAO();

        try {
            if ("editar".equals(acao)) {
                int id = Integer.parseInt(req.getParameter("id"));
                req.setAttribute("estudante", dao.buscarPorId(id));
                req.getRequestDispatcher("/WEB-INF/views/estudante-form.jsp").forward(req, resp);
            } else if ("excluir".equals(acao)) {
                int id = Integer.parseInt(req.getParameter("id"));
                dao.excluir(id);
                resp.sendRedirect(req.getContextPath() + "/estudantes");
            } else if ("novo".equals(acao)) {
                UsuarioDAO uDao = new UsuarioDAO();
                req.setAttribute("usuarios", uDao.listar());
                req.getRequestDispatcher("/WEB-INF/views/estudante-form.jsp").forward(req, resp);
            } else {
                String pesquisa = req.getParameter("pesquisa");
                if (pesquisa != null && !pesquisa.isEmpty()) {
                    req.setAttribute("estudantes", dao.pesquisar(pesquisa));
                } else {
                    req.setAttribute("estudantes", dao.listar());
                }
                req.getRequestDispatcher("/WEB-INF/views/estudantes.jsp").forward(req, resp);
            }
        } catch (SQLException e) {
            req.setAttribute("erro", "Erro: " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/views/estudantes.jsp").forward(req, resp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        EstudanteDAO eDao = new EstudanteDAO();

        try {
            String idStr = req.getParameter("id");
            Estudante e = new Estudante();
            e.setNumeroEstudante(req.getParameter("numeroEstudante"));
            e.setCurso(req.getParameter("curso"));
            e.setAno(Integer.parseInt(req.getParameter("ano")));
            e.setTelefone(req.getParameter("telefone"));

            if (idStr != null && !idStr.isEmpty()) {
                e.setId(Integer.parseInt(idStr));
                eDao.atualizar(e);
            } else {
                UsuarioDAO uDao = new UsuarioDAO();
                String nome = req.getParameter("nome");
                String email = req.getParameter("email");
                String senha = req.getParameter("senha");

                Usuario u = new Usuario();
                u.setNome(nome);
                u.setEmail(email);
                u.setSenha(senha);
                u.setTipo("ESTUDANTE");
                int usuarioId = uDao.inserir(u);
                e.setUsuarioId(usuarioId);
                eDao.inserir(e);
            }
            resp.sendRedirect(req.getContextPath() + "/estudantes");
        } catch (SQLException ex) {
            req.setAttribute("erro", "Erro: " + ex.getMessage());
            preencherEstudanteComFormulario(req);
            req.getRequestDispatcher("/WEB-INF/views/estudante-form.jsp").forward(req, resp);
        } catch (NumberFormatException ex) {
            req.setAttribute("erro", "Preencha os campos numericos corretamente.");
            preencherEstudanteComFormulario(req);
            req.getRequestDispatcher("/WEB-INF/views/estudante-form.jsp").forward(req, resp);
        }
    }

    private void preencherEstudanteComFormulario(HttpServletRequest req) {
        Estudante estudante = new Estudante();

        String id = req.getParameter("id");
        if (id != null && !id.isBlank()) {
            try {
                estudante.setId(Integer.parseInt(id));
            } catch (NumberFormatException ignored) {
                // Mantem o valor padrao quando o ID vier invalido.
            }
        }

        estudante.setNumeroEstudante(req.getParameter("numeroEstudante"));
        estudante.setCurso(req.getParameter("curso"));
        estudante.setTelefone(req.getParameter("telefone"));

        String ano = req.getParameter("ano");
        if (ano != null && !ano.isBlank()) {
            try {
                estudante.setAno(Integer.parseInt(ano));
            } catch (NumberFormatException ignored) {
                // Mantem o valor padrao quando o ano vier invalido.
            }
        }

        req.setAttribute("estudante", estudante);
    }
}
