package Exercicios.RecordClass;

record Cidade(String nome, String estado) {

    public void exibirDados() {
        System.out.println("Cidade: " + nome);
        System.out.println("Estado: " + estado);
    }
}

public class Estado {
    public static void main(String[] args) {
        Cidade cidade = new Cidade("São Paulo", "SP");
        cidade.exibirDados();
    }
}
