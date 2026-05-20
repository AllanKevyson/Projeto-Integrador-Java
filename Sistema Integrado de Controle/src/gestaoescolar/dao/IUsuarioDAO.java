package gestaoescolar.dao;

import gestaoescolar.model.Usuario;
import java.util.List;
import java.util.Optional;

/**
 * Contrato para acesso a dados de Usuário.
 *
 * Princípio ISP (Interface Segregation): interface específica para Usuario,
 * não uma interface genérica gigante.
 * Princípio DIP (Dependency Inversion): as camadas de serviço dependem desta
 * abstração, não da implementação concreta MySQL.
 */
public interface IUsuarioDAO {
    Optional<Usuario> buscarPorLoginESenha(String login, String senhaHash);
    Optional<Usuario> buscarPorId(int id);
    List<Usuario> listarAlunosPorTurma(int turmaId);
    List<Usuario> listarTodosAlunos();
}
