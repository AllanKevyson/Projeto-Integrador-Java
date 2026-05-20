package gestaoescolar.service;

import gestaoescolar.model.Nota;
import java.util.List;

/**
 * Serviço responsável pelos cálculos de média escolar.
 *
 * Criado na Etapa 7 para isolar regras de cálculo e permitir
 * testes unitários sem dependência de banco de dados.
 *
 * Princípio SRP: cuida APENAS de cálculos de média.
 */
public class CalculoMediaService {

    /** Média mínima para aprovação */
    public static final double MEDIA_APROVACAO = 6.0;

    /**
     * Calcula a média aritmética de uma lista de notas.
     *
     * @param notas lista de notas do aluno
     * @return média aritmética ou 0.0 se lista vazia
     * @throws IllegalArgumentException se a lista for nula
     */
    public double calcularMedia(List<Nota> notas) {
        if (notas == null) {
            throw new IllegalArgumentException("Lista de notas não pode ser nula.");
        }
        if (notas.isEmpty()) {
            return 0.0;
        }
        double soma = 0;
        for (Nota n : notas) {
            soma += n.getValor();
        }
        return soma / notas.size();
    }

    /**
     * Verifica se o aluno está aprovado com base na média.
     *
     * @param media média do aluno
     * @return true se media >= 6.0
     */
    public boolean isAprovado(double media) {
        return media >= MEDIA_APROVACAO;
    }

    /**
     * Calcula a nota necessária para aprovação dado um conjunto parcial de notas.
     * Útil para mostrar ao aluno quanto precisa tirar na próxima prova.
     *
     * @param notasParciais notas já lançadas
     * @param totalProvas   total de provas no período
     * @return nota mínima necessária nas provas restantes, ou 0.0 se já aprovado
     * @throws IllegalArgumentException se totalProvas <= notas já lançadas
     */
    public double calcularNotaNecessaria(List<Nota> notasParciais, int totalProvas) {
        if (notasParciais == null) {
            throw new IllegalArgumentException("Lista de notas não pode ser nula.");
        }
        if (totalProvas <= 0) {
            throw new IllegalArgumentException("Total de provas deve ser maior que zero.");
        }
        int provasRestantes = totalProvas - notasParciais.size();
        if (provasRestantes <= 0) {
            throw new IllegalArgumentException(
                "Número de provas restantes inválido. Verifique o total informado.");
        }

        double somaParcial = notasParciais.stream().mapToDouble(Nota::getValor).sum();
        double somaMinimaNecessaria = MEDIA_APROVACAO * totalProvas;
        double notaNecessaria = (somaMinimaNecessaria - somaParcial) / provasRestantes;

        return Math.max(0.0, notaNecessaria);
    }

    /**
     * Retorna a situação textual do aluno com base na média.
     *
     * @param media média calculada
     * @return "Aprovado", "Recuperação" ou "Reprovado"
     */
    public String getSituacao(double media) {
        if (media >= MEDIA_APROVACAO) {
            return "Aprovado";
        } else if (media >= 4.0) {
            return "Recuperação";
        } else {
            return "Reprovado";
        }
    }
}
