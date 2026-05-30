package Exercicios.RecordClass;

record Filme(String titulo, int ano) {

    public void exibirDados() {
        System.out.println("Título: " + titulo);
        System.out.println("Ano: " + ano);
    }
}

public class Cinema {
    public static void main(String[] args) {
        Filme filme = new Filme("Interestelar", 2014);
        filme.exibirDados();
    }
}