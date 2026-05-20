package gestaoescolar.model;

/**
 * Representa uma turma escolar.
 * Princípio SRP: apenas encapsula dados de turma.
 */
public class Turma {

    private int id;
    private String nome;
    private int professorId;

    public Turma() {}

    public Turma(int id, String nome, int professorId) {
        this.id = id;
        this.nome = nome;
        this.professorId = professorId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getProfessorId() { return professorId; }
    public void setProfessorId(int professorId) { this.professorId = professorId; }

    @Override
    public String toString() {
        return "Turma{id=" + id + ", nome='" + nome + "'}";
    }
}
