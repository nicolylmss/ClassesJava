package Exercicios.ClassesConcretas;

public class Produto {
    String nome;
    double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public void mostrarResultado() {
        System.out.println("Nome: " + nome + " Preço:" + preco);
    }

    public static void main(String[] args) {
        Produto produto1 = new Produto("Gloss Francisca", 79.90);

        produto1.mostrarResultado();
    }
}
