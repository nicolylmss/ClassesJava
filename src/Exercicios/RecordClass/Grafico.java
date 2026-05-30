package Exercicios.RecordClass;

record Coordenada(int x, int y) {

    public void exibirCoordenada() {
        System.out.println("X = " + x);
        System.out.println("Y = " + y);
    }
}

public class Grafico {
    public static void main(String[] args) {
        Coordenada ponto = new Coordenada(10, 20);
        ponto.exibirCoordenada();
    }
}