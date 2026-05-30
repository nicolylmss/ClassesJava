package Exercicios.RecordClass;

record Usuario(String login, String email) {

    public void exibirDados() {
        System.out.println("Login: " + login);
        System.out.println("Email: " + email);
    }
}

public class Conta {
    public static void main(String[] args) {
        Usuario usuario = new Usuario("n1ckzz", "n1ckzz@email.com");
        usuario.exibirDados();
    }
}
