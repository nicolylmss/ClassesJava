package Exercicios.ClassesConcretas;

public class Conta {

    int numero;
    double saldo;

    public Conta(int numero, double saldo) {
        this.numero = numero;
        this.saldo = saldo;
    }

    public void depositar(double valor) {
        saldo += valor;
        System.out.println("Novo saldo: " + saldo);
    }

    public static void main(String[] args) {
        Conta conta1 = new Conta(1234, 500.0);

        conta1.depositar(250.0);
    }
}
