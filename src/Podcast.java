public class Podcast extends Midia {
    private String apresentador;
    private int episodio;

    public Podcast(String titulo, String apresentador, int episodio, int duracaoSegundos, String genero) {
        super(titulo, duracaoSegundos, genero);
        this.apresentador = apresentador;
        this.episodio = episodio;
    }

    @Override
    public void exibir() {
        System.out.printf("🎙 %-30s | %-20s | Ep.%-3d | %s | %s%n",
                titulo, apresentador, episodio, formatarDuracao(), genero);
    }

    @Override
    public String getTipo() { return "Podcast"; }

    @Override
    public void reproduzir() {
        super.reproduzir();
        System.out.printf("   Apresentador: %s | Episódio: %d%n", apresentador, episodio);
    }

    public String getApresentador() { return apresentador; }
    public int getEpisodio()        { return episodio; }
}
