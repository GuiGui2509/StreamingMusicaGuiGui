public class Musica extends Midia {
    private String artista;
    private String album;

    public Musica(String titulo, String artista, String album, int duracaoSegundos, String genero) {
        super(titulo, duracaoSegundos, genero);
        this.artista = artista;
        this.album = album;
    }

    @Override
    public void exibir() {
        System.out.printf("🎵 %-30s | %-20s | %-20s | %s | %s%n",
                titulo, artista, album, formatarDuracao(), genero);
    }

    @Override
    public String getTipo() { return "Música"; }

    @Override
    public void reproduzir() {
        super.reproduzir();
        System.out.printf("   Artista: %s | Álbum: %s%n", artista, album);
    }

    public boolean contemArtista(String busca) {
        return artista.toLowerCase().contains(busca.toLowerCase());
    }

    public String getArtista() { return artista; }
    public String getAlbum()   { return album; }
}
