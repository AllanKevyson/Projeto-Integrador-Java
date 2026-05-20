package gestaoescolar.model;

/**
 * Representa a nota de um aluno em uma disciplina e trimestre.
 * Princípio SRP: apenas encapsula dados de nota.
 */
public class Nota {

    public enum Disciplina {
        MATEMATICA, CIENCIAS, HUMANAS, PORTUGUES
    }

    public enum Trimestre {
        PRIMEIRO, SEGUNDO, TERCEIRO
    }

    private int id;
    private int alunoId;
    private int turmaId;
    private Disciplina disciplina;
    private Trimestre trimestre;
    private double valor;

    public Nota() {}

    public Nota(int alunoId, int turmaId, Disciplina disciplina, Trimestre trimestre, double valor) {
        this.alunoId = alunoId;
        this.turmaId = turmaId;
        this.disciplina = disciplina;
        this.trimestre = trimestre;
        this.valor = valor;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getAlunoId() { return alunoId; }
    public void setAlunoId(int alunoId) { this.alunoId = alunoId; }

    public int getTurmaId() { return turmaId; }
    public void setTurmaId(int turmaId) { this.turmaId = turmaId; }

    public Disciplina getDisciplina() { return disciplina; }
    public void setDisciplina(Disciplina disciplina) { this.disciplina = disciplina; }

    public Trimestre getTrimestre() { return trimestre; }
    public void setTrimestre(Trimestre trimestre) { this.trimestre = trimestre; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    @Override
    public String toString() {
        return "Nota{aluno=" + alunoId + ", disciplina=" + disciplina +
               ", trimestre=" + trimestre + ", valor=" + valor + "}";
    }
}
