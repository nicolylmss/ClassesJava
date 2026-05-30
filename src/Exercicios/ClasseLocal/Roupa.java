package Exercicios.ClasseLocal;

public class Roupa {
    public void exibir() {
        class Etiqueta {
            void mostrar() {
                System.out.println("Título");
            }
        }

        Etiqueta e = new Etiqueta();
        e.mostrar();
    }
}
