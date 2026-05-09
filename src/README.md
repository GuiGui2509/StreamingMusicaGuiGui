# 🎵 Streaming de Música — CP5

Projeto Java que simula um sistema de streaming, aplicando os conceitos de POO do Checkpoint 5.

## 🧩 Conceitos aplicados

| Conceito | Onde |
|---|---|
| Classe abstrata | `Midia` — base para `Musica` e `Podcast` |
| Método abstrato | `exibir()` e `getTipo()` em `Midia` |
| `@Override` | `exibir()`, `getTipo()`, `reproduzir()` nas subclasses |
| Polimorfismo | `ArrayList<Midia>` armazena músicas e podcasts |
| Upcasting | `midias.add(new Musica(...))` — Musica → Midia |
| Downcasting | `(Musica) m` e `(Podcast) m` para acessar atributos específicos |
| `instanceof` | Verificação antes do downcasting em busca e estatísticas |
| Classe concreta | `Musica`, `Podcast`, `Playlist`, `Usuario` |

## 🗂️ Estrutura

```
├── Midia.java                 # Classe abstrata base
├── Musica.java                # Subclasse concreta
├── Podcast.java               # Subclasse concreta
├── Playlist.java              # Gerencia lista de mídias
├── Usuario.java               # Gerencia playlists
└── StreamingMusicaAluno.java  # Main — menu interativo
```

## ▶️ Como executar

```bash
javac *.java
java StreamingMusicaAluno
```

## 🖥️ Funcionalidades

- Cadastrar músicas e podcasts
- Listar, buscar e reproduzir mídias
- Criar e gerenciar playlists
- Estatísticas com lista polimórfica e downcasting

## 📚 Disciplina

Programação Orientada a Objetos — Java | CP5
