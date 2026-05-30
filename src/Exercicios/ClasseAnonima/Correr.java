package Exercicios.ClasseAnonima;

public class Correr {
    public static void main(String[] args) {
        Runnable r = new Runnable() {
            public void run() {
                System.out.println("Executando...");
            }
        };

        r.run();
    }
}