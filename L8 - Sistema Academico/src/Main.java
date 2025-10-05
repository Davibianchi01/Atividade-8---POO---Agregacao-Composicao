import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        Professor prof1 = new Professor("Prof. Ana");
        Professor prof2 = new Professor("Prof. Bruno");

        Disciplina poo = new Disciplina("Programação Orientada a Objetos", Arrays.asList(prof1, prof2));

        Curso cursoADS = new Curso("Análise e Desenvolvimento de Sistemas");
        Fase fase1 = new Fase(1);
        fase1.adicionarDisciplina(poo);
        cursoADS.adicionarFase(fase1);

        Aluno aluno = new Aluno("Davi", "2025001");
        aluno.matricular(cursoADS, poo);

        Avaliacao avaliacao = new Avaliacao();
        Frequencia frequencia = new Frequencia();

        prof1.registrarAvaliacao(avaliacao, 8.5);
        prof2.registrarFrequencia(frequencia, 28);

        poo.exibirConteudo();
        frequencia.calcularPercentual(30);
        System.out.println("Nota final: " + avaliacao.getNota());
    }
}
