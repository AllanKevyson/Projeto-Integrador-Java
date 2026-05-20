package gestaoescolar;

import gestaoescolar.model.Nota;
import gestaoescolar.service.CalculoMediaService;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.*;

/**
 * Testes unitários para CalculoMediaService.
 *
 * Cobre: cálculo de média, verificação de aprovação, nota necessária
 * e situação do aluno. Nenhum acesso a banco de dados.
 */
public class CalculoMediaServiceTest {

    private CalculoMediaService service;

    @Before
    public void setUp() {
        service = new CalculoMediaService();
    }

    // ---------------------------------------------------------------
    // calcularMedia()
    // ---------------------------------------------------------------

    @Test
    public void calcularMedia_comTresNotas_retornaMediaCorreta() {
        List<Nota> notas = Arrays.asList(
            nota(8.0), nota(6.0), nota(10.0)
        );
        double media = service.calcularMedia(notas);
        assertEquals(8.0, media, 0.001);
    }

    @Test
    public void calcularMedia_comUmaNota_retornaProprioValor() {
        List<Nota> notas = Collections.singletonList(nota(7.5));
        assertEquals(7.5, service.calcularMedia(notas), 0.001);
    }

    @Test
    public void calcularMedia_comListaVazia_retornaZero() {
        assertEquals(0.0, service.calcularMedia(Collections.emptyList()), 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void calcularMedia_comListaNula_lancaExcecao() {
        service.calcularMedia(null);
    }

    @Test
    public void calcularMedia_comNotasDecimais_retornaMediaCorreta() {
        List<Nota> notas = Arrays.asList(
            nota(6.5), nota(7.5), nota(8.0), nota(9.0)
        );
        // (6.5 + 7.5 + 8.0 + 9.0) / 4 = 7.75
        assertEquals(7.75, service.calcularMedia(notas), 0.001);
    }

    // ---------------------------------------------------------------
    // isAprovado()
    // ---------------------------------------------------------------

    @Test
    public void isAprovado_comMediaExatamente6_retornaTrue() {
        assertTrue(service.isAprovado(6.0));
    }

    @Test
    public void isAprovado_comMediaAcimaDe6_retornaTrue() {
        assertTrue(service.isAprovado(8.5));
    }

    @Test
    public void isAprovado_comMediaAbaixoDe6_retornaFalse() {
        assertFalse(service.isAprovado(5.9));
    }

    @Test
    public void isAprovado_comMediaZero_retornaFalse() {
        assertFalse(service.isAprovado(0.0));
    }

    // ---------------------------------------------------------------
    // getSituacao()
    // ---------------------------------------------------------------

    @Test
    public void getSituacao_mediaAcimaDe6_retornaAprovado() {
        assertEquals("Aprovado", service.getSituacao(7.0));
    }

    @Test
    public void getSituacao_mediaExatamente6_retornaAprovado() {
        assertEquals("Aprovado", service.getSituacao(6.0));
    }

    @Test
    public void getSituacao_mediaEntre4e6_retornaRecuperacao() {
        assertEquals("Recuperação", service.getSituacao(5.0));
    }

    @Test
    public void getSituacao_mediaExatamente4_retornaRecuperacao() {
        assertEquals("Recuperação", service.getSituacao(4.0));
    }

    @Test
    public void getSituacao_mediaAbaixoDe4_retornaReprovado() {
        assertEquals("Reprovado", service.getSituacao(3.9));
    }

    @Test
    public void getSituacao_mediaZero_retornaReprovado() {
        assertEquals("Reprovado", service.getSituacao(0.0));
    }

    // ---------------------------------------------------------------
    // calcularNotaNecessaria()
    // ---------------------------------------------------------------

    @Test
    public void calcularNotaNecessaria_casoPadrao_retornaNotaCorreta() {
        // 2 provas feitas: 5.0 e 4.0; total: 4 provas; média mínima: 6.0
        // Soma necessária: 6.0 * 4 = 24.0
        // Soma atual: 9.0 → faltam 15.0 em 2 provas → 7.5 cada
        List<Nota> parciais = Arrays.asList(nota(5.0), nota(4.0));
        double necessaria = service.calcularNotaNecessaria(parciais, 4);
        assertEquals(7.5, necessaria, 0.001);
    }

    @Test
    public void calcularNotaNecessaria_alunoJaAprovado_retornaZero() {
        // Notas altas → necessária seria negativa → retorna 0.0
        List<Nota> parciais = Arrays.asList(nota(10.0), nota(10.0), nota(10.0));
        double necessaria = service.calcularNotaNecessaria(parciais, 4);
        assertEquals(0.0, necessaria, 0.001);
    }

    @Test(expected = IllegalArgumentException.class)
    public void calcularNotaNecessaria_totalMenorQueProvasFeitas_lancaExcecao() {
        List<Nota> parciais = Arrays.asList(nota(5.0), nota(6.0), nota(7.0));
        service.calcularNotaNecessaria(parciais, 2); // total < feitas → inválido
    }

    @Test(expected = IllegalArgumentException.class)
    public void calcularNotaNecessaria_totalZero_lancaExcecao() {
        service.calcularNotaNecessaria(Collections.emptyList(), 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void calcularNotaNecessaria_notasNulas_lancaExcecao() {
        service.calcularNotaNecessaria(null, 4);
    }

    // ---------------------------------------------------------------
    // Utilitário
    // ---------------------------------------------------------------

    private Nota nota(double valor) {
        Nota n = new Nota();
        n.setValor(valor);
        return n;
    }
}
