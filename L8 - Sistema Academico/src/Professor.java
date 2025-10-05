public class Professor extends Pessoa {

    public Professor(String nome) {
        super(nome);
    }

    public void registrarFrequencia(Frequencia frequencia, int presencas) {
        frequencia.setPresencas(presencas);
    }

    public void registrarAvaliacao(Avaliacao avaliacao, double nota) {
        avaliacao.registrarNota(nota);
    }
}
