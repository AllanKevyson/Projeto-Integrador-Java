package gestaoescolar.dao;

import gestaoescolar.model.Nota;
import java.util.List;

/**
 * Contrato para acesso a dados de Nota.
 *
 * Princípio ISP: interface dedicada apenas a operações de Nota.
 */
public interface INotaDAO {
    void salvarOuAtualizar(Nota nota);   // upsert: INSERT ... ON DUPLICATE KEY UPDATE
    List<Nota> buscarPorAluno(int alunoId);
    List<Nota> buscarPorTurma(int turmaId);
    List<Nota> buscarTodas();
    List<Nota> buscarPorNomeAluno(String nomeFragmento); // para pesquisa do Diretor
}
