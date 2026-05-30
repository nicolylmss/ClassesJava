package Exercicios.SealedClass;

sealed class Forma permits Circulo, Quadrado {
    public void desenhar() {
        System.out.println("Desenhando forma...");
    }
}

final class Circulo extends Forma {
    public void calcularArea() {
        System.out.println("Área do círculo calculada.");
    }
}

final class Quadrado extends Forma {
    public void calcularArea() {
        System.out.println("Área do quadrado calculada.");
    }
}

public class Main {
    public static void main(String[] args) {
        Circulo c = new Circulo();
        c.desenhar();
        c.calcularArea();

        Quadrado q = new Quadrado();
        q.desenhar();
        q.calcularArea();
    }
}