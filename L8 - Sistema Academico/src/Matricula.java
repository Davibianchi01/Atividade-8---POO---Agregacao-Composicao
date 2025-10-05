public class Matricula {

        private String situacao; // Aprovado, Reprovado, etc.
        private Curso curso;
        private Disciplina disciplina;
        private Avaliacao avaliacao;
        private Frequencia frequencia;

        public Matricula(Curso curso, Disciplina disciplina) {
            this.curso = curso;
            this.disciplina = disciplina;
            this.situacao = "Matriculado";
            this.avaliacao = new Avaliacao();
            this.frequencia = new Frequencia();
        }
    }

}
