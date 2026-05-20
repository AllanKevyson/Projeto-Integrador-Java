package gestaoescolar;

import gestaoescolar.dao.INotaDAO;
import gestaoescolar.dao.IUsuarioDAO;
import gestaoescolar.model.Nota;
import gestaoescolar.model.Usuario;
import gestaoescolar.service.NotaService;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;

/**
 * Testes unitários para NotaService.
 * Usa implementações stub (in-memory) dos DAOs — sem banco de dados.
 */
public class NotaServiceTest {

    private NotaService notaService;
    private NotaDAOStub notaDAO;

    @Before
    public void setUp() {
        notaDAO = new NotaDAOStub();
        IUsuarioDAO usuarioDAO = new UsuarioDAOStub();
        notaService = new NotaService(notaDAO, usuarioDAO);
    }

    @Test
    public void lancarNota_valorValido_salvaNota() {
        Nota nota = new Nota(1, 1,
            Nota.Disciplina.MATEMATICA, Nota.Trimestre.PRIMEIRO, 8.0);
        notaService.lancarNota(nota);
        assertEquals(1, notaDAO.notas.size());
    }

    @Test(expected = IllegalArgumentException.class)
    public void lancarNota_valorAcimaDe10_lancaExcecao() {
        Nota nota = new Nota(1, 1,
            Nota.Disciplina.MATEMATICA, Nota.Trimestre.PRIMEIRO, 11.0);
        notaService.lancarNota(nota);
    }

    @Test(expected = IllegalArgumentException.class)
    public void lancarNota_valorNegativo_lancaExcecao() {
        Nota nota = new Nota(1, 1,
            Nota.Disciplina.CIENCIAS, Nota.Trimestre.PRIMEIRO, -1.0);
        notaService.lancarNota(nota);
    }

    @Test
    public void lancarNota_valorLimite0_naoLancaExcecao() {
        Nota nota = new Nota(1, 1,
            Nota.Disciplina.PORTUGUES, Nota.Trimestre.PRIMEIRO, 0.0);
        notaService.lancarNota(nota);
        assertEquals(1, notaDAO.notas.size());
    }

    @Test
    public void lancarNota_valorLimite10_naoLancaExcecao() {
        Nota nota = new Nota(1, 1,
            Nota.Disciplina.HUMANAS, Nota.Trimestre.PRIMEIRO, 10.0);
        notaService.lancarNota(nota);
        assertEquals(1, notaDAO.notas.size());
    }

    @Test
    public void consultarBoletimAluno_retornaNotasDoAluno() {
        notaDAO.notas.add(new Nota(1, 1, Nota.Disciplina.MATEMATICA, Nota.Trimestre.PRIMEIRO, 9.0));
        notaDAO.notas.add(new Nota(2, 1, Nota.Disciplina.CIENCIAS,   Nota.Trimestre.PRIMEIRO, 7.0));

        List<Nota> boletim = notaService.consultarBoletimAluno(1);
        assertEquals(1, boletim.size());
        assertEquals(9.0, boletim.get(0).getValor(), 0.001);
    }

    @Test
    public void pesquisarPorNomeAluno_fragmentoVazio_retornaTodas() {
        notaDAO.notas.add(new Nota(1, 1, Nota.Disciplina.MATEMATICA, Nota.Trimestre.PRIMEIRO, 8.0));
        notaDAO.notas.add(new Nota(2, 1, Nota.Disciplina.CIENCIAS,   Nota.Trimestre.PRIMEIRO, 7.0));

        List<Nota> resultado = notaService.pesquisarPorNomeAluno("");
        assertEquals(2, resultado.size());
    }

    // ---------------------------------------------------------------
    // Stubs in-memory
    // ---------------------------------------------------------------

    static class NotaDAOStub implements INotaDAO {
        List<Nota> notas = new ArrayList<>();

        @Override public void salvarOuAtualizar(Nota nota) { notas.add(nota); }

        @Override public List<Nota> buscarPorAluno(int alunoId) {
            List<Nota> r = new ArrayList<>();
            for (Nota n : notas) if (n.getAlunoId() == alunoId) r.add(n);
            return r;
        }

        @Override public List<Nota> buscarPorTurma(int turmaId) {
            List<Nota> r = new ArrayList<>();
            for (Nota n : notas) if (n.getTurmaId() == turmaId) r.add(n);
            return r;
        }

        @Override public List<Nota> buscarTodas() { return new ArrayList<>(notas); }

        @Override public List<Nota> buscarPorNomeAluno(String frag) { return new ArrayList<>(notas); }
    }

    static class UsuarioDAOStub implements IUsuarioDAO {
        @Override public Optional<Usuario> buscarPorLoginESenha(String l, String s) { return Optional.empty(); }
        @Override public Optional<Usuario> buscarPorId(int id) { return Optional.empty(); }
        @Override public List<Usuario> listarAlunosPorTurma(int t) { return new ArrayList<>(); }
        @Override public List<Usuario> listarTodosAlunos() { return new ArrayList<>(); }
    }
}
