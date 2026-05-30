package Exercicios.ClassesConcretas;

public class Carro {

    String marca;
    String modelo;

    public Carro(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public void exibir() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
    }

    public static void main(String[] args) {
        Carro carro1 = new Carro("Toyota", "Corolla");

        carro1.exibir();
    }
}
