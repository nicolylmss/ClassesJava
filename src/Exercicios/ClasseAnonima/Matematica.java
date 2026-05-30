package Exercicios.ClasseAnonima;

interface Operacao {
    int calcular(int a, int b);
}

public class Matematica {
    public static void main(String[] args) {
        Operacao soma = new Operacao() {
            public int calcular(int a, int b) {
                return a + b;
            }
        };

        System.out.println(soma.calcular(5, 3));
    }
}
