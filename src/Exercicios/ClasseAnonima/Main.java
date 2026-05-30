package Exercicios.ClasseAnonima;

interface Impressao {
    void imprimir();
}

public class Main {
    public static void main(String[] args) {
        Impressao i = new Impressao() {
            public void imprimir() {
                System.out.println("Imprimindo...");
            }
        };

        i.imprimir();
    }
}