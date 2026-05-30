package Exercicios.ClasseAnonima;

interface Alarme {
    void tocar();
}

public class Toque {
    public static void main(String[] args) {
        Alarme a = new Alarme() {
            public void tocar() {
                System.out.println("Alarme tocando!");
            }
        };

        a.tocar();
    }
}
