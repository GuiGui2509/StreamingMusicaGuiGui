package br.com.streaming.modelo;
import br.com.streaming.servico.Reproduzivel;
import java.util.ArrayList;

public class Playlist implements Reproduzivel {
    private String nome;
    private ArrayList<ItemReproducao> itens = new ArrayList<>();

    public Playlist(String nome) { this.nome = nome; }

    public void adicionar(ItemReproducao item) { itens.add(item); }

    @Override
    public void reproduzir() {
        System.out.println("▶ Tocando Playlist: " + nome);
        for (ItemReproducao i : itens) i.reproduzir();
    }

    @Override public void pausar() { System.out.println("⏸ Playlist pausada."); }
    @Override public void parar() { System.out.println("⏹ Playlist parada."); }
    @Override public int getDuracaoTotal() {
        return itens.stream().mapToInt(ItemReproducao::getDuracaoTotal).sum();
    }
}