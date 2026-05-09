import java.util.ArrayList;

public abstract class Midia {
    protected String titulo;
    protected int duracaoSegundos;
    protected String genero;
    protected int reproducoes;

    public Midia(String titulo, int duracaoSegundos, String genero) {
        this.titulo = titulo;
        this.duracaoSegundos = duracaoSegundos;
        this.genero = genero;
    }

    public abstract void exibir();
    public abstract String getTipo();

    public void reproduzir() {
        reproducoes++;
        System.out.printf("▶ Reproduzindo %s: %s (%s)%n", getTipo(), titulo, formatarDuracao());
    }

    protected String formatarDuracao() {
        return String.format("%d:%02d", duracaoSegundos / 60, duracaoSegundos % 60);
    }

    public boolean contemTitulo(String busca) {
        return titulo.toLowerCase().contains(busca.toLowerCase());
    }

    public String getTitulo()         { return titulo; }
    public int getDuracaoSegundos()   { return duracaoSegundos; }
    public String getGenero()         { return genero; }
    public int getReproducoes()       { return reproducoes; }
}
