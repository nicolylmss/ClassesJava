package Exercicios.SealedClass;

sealed class Midia permits LivroDigital, Video {
    protected String titulo;

    public Midia(String titulo) {
        this.titulo = titulo;
    }

    public void exibirTitulo() {
        System.out.println("Título: " + titulo);
    }
}

final class LivroDigital extends Midia {
    public LivroDigital(String titulo) {
        super(titulo);
    }
}

final class Video extends Midia {
    public Video(String titulo) {
        super(titulo);
    }
}

public class Book {
    public static void main(String[] args) {
        LivroDigital livro = new LivroDigital("Java Básico");
        livro.exibirTitulo();

        Video video = new Video("Curso de Java");
        video.exibirTitulo();
    }
}
