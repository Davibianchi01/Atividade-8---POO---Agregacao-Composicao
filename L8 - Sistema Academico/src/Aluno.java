public class Aluno extends Pessoa {

        private String matricula;
        private Matricula matriculaAtual;

        public Aluno(String nome, String matricula) {
            super(nome);
            this.matricula = matricula;
        }

        public void matricular(Curso curso, Disciplina disciplina) {
            this.matriculaAtual = new Matricula(curso, disciplina);
        }
    }

}
