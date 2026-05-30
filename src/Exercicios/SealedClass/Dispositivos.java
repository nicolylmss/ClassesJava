package Exercicios.SealedClass;

sealed class Dispositivo permits Notebook, Tablet {
    public void ligar() {
        System.out.println("Dispositivo ligado.");
    }
}

final class Notebook extends Dispositivo {
    public void programar() {
        System.out.println("Programando no notebook.");
    }
}

final class Tablet extends Dispositivo {
    public void desenhar() {
        System.out.println("Desenhando no tablet.");
    }
}

public class Dispositivos {
    public static void main(String[] args) {
        Notebook notebook = new Notebook();
        notebook.ligar();
        notebook.programar();

        Tablet tablet = new Tablet();
        tablet.ligar();
        tablet.desenhar();
    }
}
