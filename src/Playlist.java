import java.util.ArrayList;

public class Playlist {
    private String nome;
    private ArrayList<Midia> midias = new ArrayList<>();

    public Playlist(String nome) {
        this.nome = nome;
    }

    public void adicionarMusica(Midia midia) {
        midias.add(midia);
        System.out.printf("✓ \"%s\" adicionada à playlist \"%s\"%n", midia.getTitulo(), nome);
    }

    public void removerMusica(int index) {
        if (index < 0 || index >= midias.size()) {
            System.out.println("❌ Índice inválido.");
            return;
        }
        System.out.printf("✓ \"%s\" removida da playlist \"%s\"%n", midias.get(index).getTitulo(), nome);
        midias.remove(index);
    }

    public void listarMusicas() {
        if (midias.isEmpty()) { System.out.println("Playlist vazia."); return; }
        System.out.printf("%n▶ Playlist: %s (%d itens)%n", nome, midias.size());
        for (int i = 0; i < midias.size(); i++) {
            System.out.printf("  [%d] ", i + 1);
            midias.get(i).exibir();
        }
    }

    public void reproduzirTodas() {
        System.out.printf("%n▶▶ Reproduzindo playlist: %s%n", nome);
        for (Midia m : midias) m.reproduzir();
    }

    public int getDuracaoTotal() {
        return midias.stream().mapToInt(Midia::getDuracaoSegundos).sum();
    }

    public String getNome()              { return nome; }
    public ArrayList<Midia> getMidias()  { return midias; }
    public int getTamanho()              { return midias.size(); }
}
