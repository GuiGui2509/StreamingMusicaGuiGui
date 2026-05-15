package br.com.streaming.modelo;

public class Musica extends ItemReproducao {
    private String artista;
    private String album;

    public Musica(String titulo, String artista, String album, int duracaoSegundos, String genero) {
        super(titulo, duracaoSegundos, genero);
        this.artista = artista;
        this.album = album;
    }

    @Override
    public void exibir() {
        System.out.printf("🎵 %-20s | %-15s | %-15s | %s%n", titulo, artista, album, formatarDuracao());
    }

    @Override
    public String getTipo() { return "Música"; }
    public String getArtista() { return artista; }
}