package ao.ojj.ojjsistema.util;

import ao.ojj.ojjsistema.model.TipoUsuario;
import ao.ojj.ojjsistema.model.Usuario;

public final class PermissoesUtil {

    private PermissoesUtil() {
    }

    public static boolean isAdministrador(String tipo) {
        return TipoUsuario.ADMIN == TipoUsuario.from(tipo);
    }

    public static boolean isFuncionario(String tipo) {
        return TipoUsuario.FUNCIONARIO == TipoUsuario.from(tipo);
    }

    public static boolean isEstudante(String tipo) {
        return TipoUsuario.ESTUDANTE == TipoUsuario.from(tipo);
    }

    public static boolean isAdministrador(Usuario usuario) {
        return usuario != null && isAdministrador(usuario.getTipo());
    }

    public static boolean isFuncionario(Usuario usuario) {
        return usuario != null && isFuncionario(usuario.getTipo());
    }

    public static boolean isEstudante(Usuario usuario) {
        return usuario != null && isEstudante(usuario.getTipo());
    }

    public static boolean podeGerenciarAtendimentos(String tipo) {
        return isAdministrador(tipo) || isFuncionario(tipo);
    }

    public static boolean podeAdicionarFuncionario(String tipo) {
        return isAdministrador(tipo);
    }

    public static boolean podeGerenciarEstudantes(String tipo) {
        return isAdministrador(tipo) || isFuncionario(tipo);
    }

    public static boolean podeGerenciarAtendimentos(Usuario usuario) {
        return usuario != null && podeGerenciarAtendimentos(usuario.getTipo());
    }

    public static boolean podeAdicionarFuncionario(Usuario usuario) {
        return usuario != null && podeAdicionarFuncionario(usuario.getTipo());
    }

    public static boolean podeGerenciarEstudantes(Usuario usuario) {
        return usuario != null && podeGerenciarEstudantes(usuario.getTipo());
    }

    public static boolean podeSolicitarServico(String tipo) {
        return isEstudante(tipo);
    }

    public static boolean podeVerPerfil(String tipo) {
        return isEstudante(tipo);
    }

    public static boolean podeVerificarPedido(String tipo) {
        return isEstudante(tipo);
    }

    public static boolean podeModificarPerfil(String tipo) {
        return isEstudante(tipo);
    }
}
