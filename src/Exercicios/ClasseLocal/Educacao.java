package Exercicios.ClasseLocal;

public class Educacao {
    public void cumprimentar() {
        class Saudacao {
            void mostrar() {
                System.out.println("Bem-vindo!");
            }
        }

        Saudacao s = new Saudacao();
        s.mostrar();
    }
}
