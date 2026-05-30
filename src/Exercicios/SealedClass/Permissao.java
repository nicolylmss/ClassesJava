package Exercicios.SealedClass;

sealed class UsuarioSistema permits Administrador, Cliente {
    protected String nome;

    public UsuarioSistema(String nome) {
        this.nome = nome;
    }

    public void exibirNome() {
        System.out.println("Usuário: " + nome);
    }
}

final class Administrador extends UsuarioSistema {
    public Administrador(String nome) {
        super(nome);
    }

    public void gerenciarSistema() {
        System.out.println("Gerenciando sistema...");
    }
}

final class Cliente extends UsuarioSistema {
    public Cliente(String nome) {
        super(nome);
    }

    public void realizarCompra() {
        System.out.println("Compra realizada.");
    }
}

public class Permissao {
    public static void main(String[] args) {
        Administrador admin = new Administrador("Carlos");
        admin.exibirNome();
        admin.gerenciarSistema();

        Cliente cliente = new Cliente("Ana");
        cliente.exibirNome();
        cliente.realizarCompra();
    }
}
