package br.com.streaming.modelo;
import br.com.streaming.servico.Baixavel;
import java.util.ArrayList;

public class UsuarioPremium extends Usuario implements Baixavel {
    private ArrayList<Musica> downloads = new ArrayList<>();

    public UsuarioPremium(String nome) { super(nome); }

    @Override
    public void baixar(Musica musica) {
        downloads.add(musica);
        System.out.println("⬇ Download de '" + musica.getTitulo() + "' concluído!");
    }

    @Override public void removerDownload(Musica m) { downloads.remove(m); }
    @Override public boolean estaBaixada(Musica m) { return downloads.contains(m); }
    @Override public int getTamanhoBaixados() { return downloads.size(); }
}