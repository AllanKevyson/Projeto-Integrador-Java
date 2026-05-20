package gestaoescolar.model;

/**
 * Representa um usuário do sistema.
 * Princípio SRP: esta classe apenas armazena dados do usuário,
 * sem lógica de negócio ou acesso a banco.
 */
public class Usuario {

    public enum Perfil {
        ADMINISTRADOR, PROFESSOR, ALUNO, DIRETOR
    }

    private int id;
    private String nome;
    private String login;
    private String senha;
    private Perfil perfil;
    private Integer turmaId; // usado para professores e alunos

    public Usuario() {}

    public Usuario(int id, String nome, String login, String senha, Perfil perfil) {
        this.id = id;
        this.nome = nome;
        this.login = login;
        this.senha = senha;
        this.perfil = perfil;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getLogin() { return login; }
    public void setLogin(String login) { this.login = login; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public Perfil getPerfil() { return perfil; }
    public void setPerfil(Perfil perfil) { this.perfil = perfil; }

    public Integer getTurmaId() { return turmaId; }
    public void setTurmaId(Integer turmaId) { this.turmaId = turmaId; }

    @Override
    public String toString() {
        return "Usuario{id=" + id + ", nome='" + nome + "', perfil=" + perfil + "}";
    }
}
