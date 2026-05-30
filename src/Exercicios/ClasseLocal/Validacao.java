package Exercicios.ClasseLocal;

public class Validacao {
    public void validar() {
        class Validador {
            boolean positivo(int n) {
                return n > 0;
            }
        }

        Validador v = new Validador();
        System.out.println(v.positivo(10));
    }
}
