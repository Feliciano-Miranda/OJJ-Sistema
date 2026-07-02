package ao.ojj.ojjsistema.util;

import org.mindrot.jbcrypt.BCrypt;

public final class SenhaUtil {

    private SenhaUtil() {
    }

    public static String gerarHash(String senha) {
        return BCrypt.hashpw(senha, BCrypt.gensalt(12));
    }

    public static boolean verificar(String senha, String hash) {
        if (senha == null || hash == null || hash.isBlank()) {
            return false;
        }

        if (!hash.startsWith("$2a$") && !hash.startsWith("$2b$") && !hash.startsWith("$2y$")) {
            return senha.equals(hash);
        }

        return BCrypt.checkpw(senha, hash);
    }

    public static boolean precisaMigrar(String hash) {
        return hash == null || (!hash.startsWith("$2a$") && !hash.startsWith("$2b$") && !hash.startsWith("$2y$"));
    }
}
