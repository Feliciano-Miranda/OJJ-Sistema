package ao.ojj.ojjsistema.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PermissoesUtilTest {

    @Test
    void deveIdentificarPerfisCorretamente() {
        assertTrue(PermissoesUtil.isAdministrador("ADMIN"));
        assertTrue(PermissoesUtil.isFuncionario("FUNCIONARIO"));
        assertTrue(PermissoesUtil.isEstudante("ESTUDANTE"));

        assertFalse(PermissoesUtil.isAdministrador("FUNCIONARIO"));
        assertFalse(PermissoesUtil.isFuncionario("ESTUDANTE"));
        assertFalse(PermissoesUtil.isEstudante("ADMIN"));
    }

    @Test
    void funcionarioDeveGerirSistemaExceptoCadastroDeFuncionarios() {
        assertTrue(PermissoesUtil.podeGerenciarEstudantes("FUNCIONARIO"));
        assertTrue(PermissoesUtil.podeGerenciarAtendimentos("FUNCIONARIO"));
        assertFalse(PermissoesUtil.podeAdicionarFuncionario("FUNCIONARIO"));
    }

    @Test
    void administradorDeveManterTodasAsAcoesAdministrativas() {
        assertTrue(PermissoesUtil.podeGerenciarEstudantes("ADMIN"));
        assertTrue(PermissoesUtil.podeGerenciarAtendimentos("ADMIN"));
        assertTrue(PermissoesUtil.podeAdicionarFuncionario("ADMIN"));
    }

    @Test
    void estudanteDeveFicarRestritoAoProprioFluxoAcademico() {
        assertFalse(PermissoesUtil.podeGerenciarEstudantes("ESTUDANTE"));
        assertFalse(PermissoesUtil.podeGerenciarAtendimentos("ESTUDANTE"));
        assertFalse(PermissoesUtil.podeAdicionarFuncionario("ESTUDANTE"));
        assertTrue(PermissoesUtil.podeSolicitarServico("ESTUDANTE"));
        assertTrue(PermissoesUtil.podeVerPerfil("ESTUDANTE"));
        assertTrue(PermissoesUtil.podeVerificarPedido("ESTUDANTE"));
        assertTrue(PermissoesUtil.podeModificarPerfil("ESTUDANTE"));
    }
}
