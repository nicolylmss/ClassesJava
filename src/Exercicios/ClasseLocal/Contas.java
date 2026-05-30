package Exercicios.ClasseLocal;

public class Contas {
    public void calcular() {
        class Calculadora {
            int somar(int a, int b) {
                return a + b;
            }
        }

        Calculadora c = new Calculadora();
        System.out.println(c.somar(5, 3));
    }
}
