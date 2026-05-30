package Exercicios.ClasseLocal;

public class Exemplo {
    public void exibir() {
        class Mensagem {
            void mostrar() {
                System.out.println("Olá!");
            }
        }

        Mensagem m = new Mensagem();
        m.mostrar();
    }
}