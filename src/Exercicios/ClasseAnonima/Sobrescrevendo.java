package Exercicios.ClasseAnonima;

public class Sobrescrevendo {
    public static void main(String[] args) {
        Object obj = new Object() {
            public String toString() {
                return "Classe Anônima";
            }
        };

        System.out.println(obj);
    }
}