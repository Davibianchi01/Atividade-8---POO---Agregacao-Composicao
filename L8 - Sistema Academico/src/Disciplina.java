import java.util.List;

public class Disciplina {
    private String nome;
    private List<Professor> professores;

    public Disciplina(String nome, List<Professor> professores) {
        this.nome = nome;
        this.professores = professores;
    }

    public String getNome() {
        return nome;
    }

    public void exibirConteudo() {
        System.out.println("Conteúdo da disciplina: " + nome);
    }
}
