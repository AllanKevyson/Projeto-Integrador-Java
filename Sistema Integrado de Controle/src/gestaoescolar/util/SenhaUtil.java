package gestaoescolar.util;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * Utilitário para hash e verificação de senhas.
 *
 * Princípio SRP: responsável apenas pela segurança de senhas.
 * Code smell corrigido: senhas eram comparadas em texto puro no sistema
 * desktop. Esta classe centraliza o hash SHA-256.
 *
 * NOTA PARA PRODUÇÃO: substituir SHA-256 por BCrypt (adicionar
 * dependência org.mindrot:jbcrypt para maior segurança).
 */
public class SenhaUtil {

    private SenhaUtil() {}

    /**
     * Gera o hash SHA-256 de uma senha em texto puro.
     */
    public static String hash(String senhaPlana) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] bytes = md.digest(senhaPlana.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Algoritmo SHA-256 indisponível.", e);
        }
    }

    /**
     * Verifica se uma senha em texto puro corresponde ao hash armazenado.
     */
    public static boolean verificar(String senhaPlana, String hashArmazenado) {
        return hash(senhaPlana).equals(hashArmazenado);
    }
}
