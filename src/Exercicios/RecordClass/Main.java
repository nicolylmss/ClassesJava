package Exercicios.RecordClass;

record Produto(String nome, double preco) {

    public void exibirDados() {
        System.out.println("Produto: " + nome);
        System.out.println("Preço: R$" + preco);
    }
}

public class Main {
    public static void main(String[] args) {
        Produto produto = new Produto("Mouse Gamer", 149.90);
        produto.exibirDados();
    }
}
