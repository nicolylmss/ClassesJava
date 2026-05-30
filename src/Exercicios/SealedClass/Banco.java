package Exercicios.SealedClass;

sealed class Conta permits ContaCorrente, ContaPoupanca {
    protected double saldo = 1000;

    public void mostrarSaldo() {
        System.out.println("Saldo: R$" + saldo);
    }
}

final class ContaCorrente extends Conta {
    public void sacar(double valor) {
        saldo -= valor;
    }
}

final class ContaPoupanca extends Conta {
    public void renderJuros() {
        saldo *= 1.05;
    }
}

public class Banco {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente();
        cc.sacar(200);
        cc.mostrarSaldo();

        ContaPoupanca cp = new ContaPoupanca();
        cp.renderJuros();
        cp.mostrarSaldo();
    }
}
