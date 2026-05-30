package Exercicios.ClassesConcretas;

    public class Aluno {

        String nome;
        double nota;

        public Aluno(String nome, double nota) {
            this.nome = nome;
            this.nota = nota;
        }

        public void mostrarResultado() {
            System.out.println("Nome: " + nome + " Nota:" + nota);
        }

        public static void main(String[] args) {
            Aluno aluno1 = new Aluno("Carlos", 7.5);

            aluno1.mostrarResultado();
        }
    }



