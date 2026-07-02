package ao.ojj.ojjsistema.model;

public enum TipoUsuario {
    ADMIN,
    FUNCIONARIO,
    ESTUDANTE;

    public static TipoUsuario from(String valor) {
        if (valor == null || valor.isBlank()) {
            return null;
        }

        try {
            return TipoUsuario.valueOf(valor.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
