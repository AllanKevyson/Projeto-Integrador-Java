package gestaoescolar.service;

import gestaoescolar.dao.INotaDAO;
import gestaoescolar.dao.IUsuarioDAO;
import gestaoescolar.model.Nota;
import gestaoescolar.model.Usuario;

import java.util.List;

/**
 * Serviço com regras de negócio relacionadas a notas.
 *
 * Princípio SRP: cuida APENAS da lógica de negócio de notas.
 * Princípio DIP: depende de abstrações (interfaces), não de implementações.
 * Princípio OCP: novas regras podem ser adicionadas sem alterar DAOs ou UI.
 *
 * Code smell corrigido: validações de nota estavam duplicadas em vários
 * formulários Swing. Agora centralizadas aqui.
 */
public class NotaService {

    private final INotaDAO notaDAO;
    private final IUsuarioDAO usuarioDAO;

    public NotaService(INotaDAO notaDAO, IUsuarioDAO usuarioDAO) {
        this.notaDAO = notaDAO;
        this.usuarioDAO = usuarioDAO;
    }

    /**
     * Lança ou atualiza uma nota, validando o valor antes.
     *
     * @throws IllegalArgumentException se o valor estiver fora do intervalo [0, 10].
     */
    public void lancarNota(Nota nota) {
        validarValorNota(nota.getValor());
        notaDAO.salvarOuAtualizar(nota);
    }

    /**
     * Retorna o boletim do aluno (somente suas próprias notas).
     * Garante privacidade: o aluno vê apenas suas notas.
     */
    public List<Nota> consultarBoletimAluno(int alunoId) {
        return notaDAO.buscarPorAluno(alunoId);
    }

    /**
     * Retorna todas as notas da turma do professor (visão do professor).
     */
    public List<Nota> consultarNotasPorTurma(int turmaId) {
        return notaDAO.buscarPorTurma(turmaId);
    }

    /**
     * Retorna todos os alunos da turma do professor para exibição.
     */
    public List<Usuario> listarAlunosDaTurma(int turmaId) {
        return usuarioDAO.listarAlunosPorTurma(turmaId);
    }

    /**
     * Pesquisa notas por fragmento do nome do aluno (visão do Diretor).
     */
    public List<Nota> pesquisarPorNomeAluno(String fragmento) {
        if (fragmento == null || fragmento.isBlank()) {
            return notaDAO.buscarTodas();
        }
        return notaDAO.buscarPorNomeAluno(fragmento);
    }

    /**
     * Retorna todas as notas de todos os alunos (visão global do Diretor).
     */
    public List<Nota> consultarTodasAsNotas() {
        return notaDAO.buscarTodas();
    }

    // --- regras de negócio privadas ---

    private void validarValorNota(double valor) {
        if (valor < 0.0 || valor > 10.0) {
            throw new IllegalArgumentException(
                "Nota inválida: " + valor + ". O valor deve estar entre 0,0 e 10,0.");
        }
    }
}
