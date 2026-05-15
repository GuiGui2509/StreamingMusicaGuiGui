# 🎵 Sistema de Streaming de Música - Checkpoint 6

Este projeto simula uma plataforma de streaming de áudio, desenvolvida como parte do Checkpoint de Programação Orientada a Objetos. O foco principal é a aplicação de conceitos avançados de POO, como herança, interfaces e organização por pacotes.

---

## Funcionalidades Implementadas

- **Gestão de Mídias:** Cadastro e listagem de Músicas e Podcasts.
- **Playlists:** Criação de listas de reprodução dinâmicas que aceitam qualquer item reproduzível.
- **Sistema de Usuários:** Diferenciação entre usuários Free e Premium.
- **Downloads:** Funcionalidade exclusiva para usuários Premium através da interface `Baixavel`.
- **Estatísticas:** Contador de reproduções e busca por título/artista.

---

## Arquitetura e Conceitos de POO

O projeto foi estruturado seguindo as melhores práticas de organização Java:

- **Abstração:** Classe `ItemReproducao` define a base para todos os itens de áudio.
- **Herança:** `Musica` e `Podcast` herdam atributos e comportamentos da classe base.
- **Interfaces:** - `Reproduzivel`: Garante que classes possam ser tocadas, pausadas e paradas.
    - `Baixavel`: Define o contrato para itens que suportam modo offline (exclusivo Premium).
- **Polimorfismo:** Tratamento de diferentes tipos de mídia em uma única lista de reprodução.
- **Encapsulamento:** Uso rigoroso de modificadores de acesso (`private`, `protected`) e métodos Getter/Setter.

### Organização de Pacotes:
* `br.com.streaming.modelo`: Classes de domínio e entidades.
* `br.com.streaming.servico`: Interfaces e regras de negócio.
* `br.com.streaming.principal`: Classe executável (`main`).

---