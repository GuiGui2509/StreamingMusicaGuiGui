package br.com.streaming.modelo;
import br.com.streaming.servico.Reproduzivel;

public abstract class ItemReproducao implements Reproduzivel {
    protected String titulo;
    protected int duracaoSegundos;
    protected String genero;
    protected int reproducoes;

    public ItemReproducao(String titulo, int duracaoSegundos, String genero) {
        this.titulo = titulo;
        this.duracaoSegundos = duracaoSegundos;
        this.genero = genero;
    }

    public abstract void exibir();
    public abstract String getTipo();

    @Override
    public void reproduzir() {
        reproducoes++;
        System.out.printf("▶ Reproduzindo %s: %s (%s)%n", getTipo(), titulo, formatarDuracao());
    }

    @Override
    public void pausar() { System.out.println("⏸ Pausado: " + titulo); }

    @Override
    public void parar() { System.out.println("⏹ Parado: " + titulo); }

    @Override
    public int getDuracaoTotal() { return duracaoSegundos; }

    protected String formatarDuracao() {
        return String.format("%d:%02d", duracaoSegundos / 60, duracaoSegundos % 60);
    }

    public String getTitulo() { return titulo; }
}