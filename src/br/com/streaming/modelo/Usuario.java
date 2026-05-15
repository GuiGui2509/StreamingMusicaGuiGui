package br.com.streaming.modelo;
import java.util.ArrayList;

public class Usuario {
    protected String nome;
    protected ArrayList<Playlist> playlists = new ArrayList<>();

    public Usuario(String nome) { this.nome = nome; }
    public void criarPlaylist(String n) { playlists.add(new Playlist(n)); }
    public ArrayList<Playlist> getPlaylists() { return playlists; }
}