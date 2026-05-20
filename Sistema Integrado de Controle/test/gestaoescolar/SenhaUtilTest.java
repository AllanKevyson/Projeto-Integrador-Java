package gestaoescolar;

import gestaoescolar.util.SenhaUtil;
import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Testes unitários para SenhaUtil.
 * Verifica geração de hash e verificação de senha sem acesso a banco.
 */
public class SenhaUtilTest {

    @Test
    public void hash_mesmaSenha_geraHashIdentico() {
        String h1 = SenhaUtil.hash("minhasenha");
        String h2 = SenhaUtil.hash("minhasenha");
        assertEquals(h1, h2);
    }

    @Test
    public void hash_senhasDiferentes_geramHashesDiferentes() {
        String h1 = SenhaUtil.hash("senha1");
        String h2 = SenhaUtil.hash("senha2");
        assertNotEquals(h1, h2);
    }

    @Test
    public void hash_retorna64Caracteres() {
        // SHA-256 → 64 caracteres hexadecimais
        String hash = SenhaUtil.hash("qualquercoisa");
        assertEquals(64, hash.length());
    }

    @Test
    public void verificar_senhaCorreta_retornaTrue() {
        String hash = SenhaUtil.hash("senha123");
        assertTrue(SenhaUtil.verificar("senha123", hash));
    }

    @Test
    public void verificar_senhaErrada_retornaFalse() {
        String hash = SenhaUtil.hash("senha123");
        assertFalse(SenhaUtil.verificar("senhaErrada", hash));
    }

    @Test
    public void verificar_hashVazio_retornaFalse() {
        assertFalse(SenhaUtil.verificar("senha123", ""));
    }

    @Test
    public void hash_senhaVazia_geraHashValido() {
        // Não lança exceção — hash de string vazia é válido
        String hash = SenhaUtil.hash("");
        assertNotNull(hash);
        assertEquals(64, hash.length());
    }
}
