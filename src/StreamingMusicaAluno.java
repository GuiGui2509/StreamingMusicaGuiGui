import java.util.ArrayList;
import java.util.Scanner;

public class StreamingMusicaAluno {

    static ArrayList<Midia> midias = new ArrayList<>();
    static Usuario usuario = new Usuario();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        usuario.nome = "Usuário";
        adicionarMidiasTeste();

        int opcao;
        do {
            exibirMenu();
            opcao = Integer.parseInt(scanner.nextLine());
            processarOpcao(opcao);
        } while (opcao != 0);

        scanner.close();
    }

    static void exibirMenu() {
        System.out.println("\n=== SISTEMA DE STREAMING DE MÚSICA ===");
        System.out.println("1. Cadastrar música");
        System.out.println("2. Cadastrar podcast");
        System.out.println("3. Listar todas as mídias");
        System.out.println("4. Buscar mídia");
        System.out.println("5. Reproduzir mídia");
        System.out.println("6. Criar playlist");
        System.out.println("7. Gerenciar playlists");
        System.out.println("8. Exibir estatísticas");
        System.out.println("0. Sair");
        System.out.print("Escolha: ");
    }

    static void processarOpcao(int opcao) {
        switch (opcao) {
            case 1: cadastrarMusica(); break;
            case 2: cadastrarPodcast(); break;
            case 3: listarMidias(); break;
            case 4: buscarMidia(); break;
            case 5: reproduzirMidia(); break;
            case 6: criarPlaylist(); break;
            case 7: gerenciarPlaylists(); break;
            case 8: exibirEstatisticas(); break;
            case 0: break;
            default: System.out.println("❌ Opção inválida!");
        }
    }

    static void cadastrarMusica() {
        System.out.print("Título: ");       String titulo  = scanner.nextLine();
        System.out.print("Artista: ");      String artista = scanner.nextLine();
        System.out.print("Álbum: ");        String album   = scanner.nextLine();
        System.out.print("Duração (s): ");  int duracao    = Integer.parseInt(scanner.nextLine());
        System.out.print("Gênero: ");       String genero  = scanner.nextLine();

        midias.add(new Musica(titulo, artista, album, duracao, genero));
        System.out.println("✓ Música cadastrada!");
    }

    static void cadastrarPodcast() {
        System.out.print("Título: ");         String titulo       = scanner.nextLine();
        System.out.print("Apresentador: ");   String apresentador = scanner.nextLine();
        System.out.print("Episódio nº: ");    int episodio        = Integer.parseInt(scanner.nextLine());
        System.out.print("Duração (s): ");    int duracao         = Integer.parseInt(scanner.nextLine());
        System.out.print("Categoria: ");      String genero       = scanner.nextLine();

        midias.add(new Podcast(titulo, apresentador, episodio, duracao, genero));
        System.out.println("✓ Podcast cadastrado!");
    }

    static void listarMidias() {
        if (midias.isEmpty()) { System.out.println("Nenhuma mídia cadastrada."); return; }
        System.out.println();
        for (int i = 0; i < midias.size(); i++) {
            System.out.printf("[%d] ", i + 1);
            midias.get(i).exibir();
        }
    }

    static void buscarMidia() {
        System.out.print("Buscar: ");
        String busca = scanner.nextLine();
        boolean achou = false;

        for (Midia m : midias) {
            boolean encontrado = m.contemTitulo(busca);
            if (!encontrado && m instanceof Musica)
                encontrado = ((Musica) m).contemArtista(busca);
            if (encontrado) { m.exibir(); achou = true; }
        }

        if (!achou) System.out.println("Nenhuma mídia encontrada.");
    }

    static void reproduzirMidia() {
        listarMidias();
        System.out.print("Número da mídia: ");
        int idx = Integer.parseInt(scanner.nextLine()) - 1;
        if (idx < 0 || idx >= midias.size()) { System.out.println("❌ Inválido."); return; }

        Midia m = midias.get(idx);
        m.reproduzir();

        if (m instanceof Musica) {
            Musica musica = (Musica) m;
            System.out.printf("   🎸 Artista: %s%n", musica.getArtista());
        } else if (m instanceof Podcast) {
            Podcast pod = (Podcast) m;
            System.out.printf("   🎙 Episódio %d por %s%n", pod.getEpisodio(), pod.getApresentador());
        }
    }

    static void criarPlaylist() {
        System.out.print("Nome da playlist: ");
        usuario.criarPlaylist(scanner.nextLine());
    }

    static void gerenciarPlaylists() {
        usuario.listarPlaylists();
        if (usuario.getPlaylists().isEmpty()) return;

        System.out.print("Escolha a playlist: ");
        Playlist p = usuario.getPlaylist(Integer.parseInt(scanner.nextLine()) - 1);
        if (p == null) return;

        System.out.println("1. Adicionar mídia  2. Remover mídia  3. Listar  4. Reproduzir todas");
        System.out.print("Opção: ");
        int op = Integer.parseInt(scanner.nextLine());

        switch (op) {
            case 1:
                listarMidias();
                System.out.print("Número da mídia: ");
                int idx = Integer.parseInt(scanner.nextLine()) - 1;
                if (idx >= 0 && idx < midias.size()) p.adicionarMusica(midias.get(idx));
                break;
            case 2:
                p.listarMusicas();
                System.out.print("Número para remover: ");
                p.removerMusica(Integer.parseInt(scanner.nextLine()) - 1);
                break;
            case 3:
                p.listarMusicas();
                break;
            case 4:
                p.reproduzirTodas();
                break;
        }
    }

    static void exibirEstatisticas() {
        int totalMidias    = midias.size();
        int totalMusicas   = 0;
        int totalPodcasts  = 0;
        int duracaoTotal   = 0;
        int maisReproduzida = -1;
        int maxRep         = -1;

        for (int i = 0; i < midias.size(); i++) {
            Midia m = midias.get(i);
            duracaoTotal += m.getDuracaoSegundos();

            if (m instanceof Musica)  totalMusicas++;
            if (m instanceof Podcast) totalPodcasts++;

            if (m.getReproducoes() > maxRep) {
                maxRep = m.getReproducoes();
                maisReproduzida = i;
            }
        }

        System.out.println("\n=== ESTATÍSTICAS ===");
        System.out.printf("Total de mídias  : %d (músicas: %d | podcasts: %d)%n",
                totalMidias, totalMusicas, totalPodcasts);
        System.out.printf("Duração total    : %d min %d s%n",
                duracaoTotal / 60, duracaoTotal % 60);
        System.out.printf("Playlists criadas: %d%n", usuario.getPlaylists().size());

        if (maisReproduzida >= 0 && maxRep > 0)
            System.out.printf("Mais reproduzida : %s (%d×)%n",
                    midias.get(maisReproduzida).getTitulo(), maxRep);

        System.out.println("\n--- Lista polimórfica (upcasting) ---");
        ArrayList<Midia> lista = new ArrayList<>(midias);
        for (Midia m : lista) {
            System.out.printf("  [%s] %s", m.getTipo(), m.getTitulo());
            if (m instanceof Musica)
                System.out.printf(" — Artista: %s", ((Musica) m).getArtista());
            else if (m instanceof Podcast)
                System.out.printf(" — Ep.%d", ((Podcast) m).getEpisodio());
            System.out.println();
        }
    }

    static void adicionarMidiasTeste() {
        midias.add(new Musica("Bohemian Rhapsody", "Queen", "A Night at the Opera", 354, "Rock"));
        midias.add(new Musica("Stairway to Heaven", "Led Zeppelin", "Led Zeppelin IV", 482, "Rock"));
        midias.add(new Podcast("Hipsters on Fire", "Alura", 210, 3600, "Tecnologia"));
    }
}
