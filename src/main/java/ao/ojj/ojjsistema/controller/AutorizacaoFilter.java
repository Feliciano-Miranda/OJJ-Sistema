package ao.ojj.ojjsistema.controller;

import ao.ojj.ojjsistema.model.Usuario;
import ao.ojj.ojjsistema.util.PermissoesUtil;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebFilter("/*")
public class AutorizacaoFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String path = req.getServletPath();
        if (isLivre(path)) {
            chain.doFilter(request, response);
            return;
        }

        Usuario usuario = (Usuario) req.getSession().getAttribute("usuarioLogado");
        if (usuario == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        if (!temAcesso(req, usuario)) {
            resp.sendError(HttpServletResponse.SC_FORBIDDEN, "Acesso restrito.");
            return;
        }

        chain.doFilter(request, response);
    }

    private boolean isLivre(String path) {
        return "/login".equals(path)
                || "/logout".equals(path)
                || "/index.jsp".equals(path)
                || path.startsWith("/assets/")
                || path.startsWith("/css/")
                || path.startsWith("/js/")
                || path.startsWith("/images/");
    }

    private boolean temAcesso(HttpServletRequest req, Usuario usuario) {
        String path = req.getServletPath();

        if ("/dashboard".equals(path)) {
            return true;
        }

        if ("/funcionarios".equals(path)) {
            return PermissoesUtil.podeAdicionarFuncionario(usuario);
        }

        if ("/estudantes".equals(path)) {
            return podeAcessarEstudantes(req, usuario);
        }

        if ("/atendimentos".equals(path)) {
            return podeAcessarAtendimentos(req, usuario);
        }

        return true;
    }

    private boolean podeAcessarEstudantes(HttpServletRequest req, Usuario usuario) {
        if (PermissoesUtil.podeGerenciarEstudantes(usuario)) {
            return true;
        }

        if (!PermissoesUtil.isEstudante(usuario)) {
            return false;
        }

        String acao = req.getParameter("acao");
        if ("POST".equalsIgnoreCase(req.getMethod())) {
            return true;
        }

        return "perfil".equals(acao) || ("editar".equals(acao) && req.getParameter("id") == null);
    }

    private boolean podeAcessarAtendimentos(HttpServletRequest req, Usuario usuario) {
        if (PermissoesUtil.podeGerenciarAtendimentos(usuario)) {
            return true;
        }

        if (!PermissoesUtil.isEstudante(usuario)) {
            return false;
        }

        String acao = req.getParameter("acao");
        if ("status".equals(acao)) {
            return false;
        }

        return true;
    }
}
