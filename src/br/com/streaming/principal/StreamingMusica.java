package br.com.streaming.principal;

import br.com.streaming.modelo.*;

public class StreamingMusica {
    public static void main(String[] args) {
        // Criando catálogo
        Musica m1 = new Musica("Bohemian Rhapsody", "Queen", "Opera", 354, "Rock");

        // Demonstrando Usuário Premium e Interface Baixavel
        UsuarioPremium aluno = new UsuarioPremium("Dev Aluno");

        System.out.println("--- Teste de Sistema ---");
        m1.exibir();
        m1.reproduzir();

        // Contrato da Interface Baixavel
        aluno.baixar(m1);
        System.out.println("Total de itens baixados: " + aluno.getTamanhoBaixados());

        System.out.println("\n✅ Checkpoint Final: Estrutura de pacotes e interfaces OK!");
    }
}