import java.util.ArrayList;

public class Usuario {
    public String nome;
    private ArrayList<Playlist> playlists = new ArrayList<>();

    public void criarPlaylist(String nome) {
        playlists.add(new Playlist(nome));
        System.out.printf("✓ Playlist \"%s\" criada!%n", nome);
    }

    public void listarPlaylists() {
        if (playlists.isEmpty()) { System.out.println("Nenhuma playlist criada."); return; }
        System.out.println("\nSuas playlists:");
        for (int i = 0; i < playlists.size(); i++)
            System.out.printf("  [%d] %s (%d itens)%n",
                    i + 1, playlists.get(i).getNome(), playlists.get(i).getTamanho());
    }

    public Playlist getPlaylist(int index) {
        if (index < 0 || index >= playlists.size()) {
            System.out.println("❌ Playlist não encontrada.");
            return null;
        }
        return playlists.get(index);
    }

    public ArrayList<Playlist> getPlaylists() { return playlists; }
}
