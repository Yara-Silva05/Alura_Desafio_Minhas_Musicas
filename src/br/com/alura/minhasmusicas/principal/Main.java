package br.com.alura.minhasmusicas.principal;

import br.com.alura.minhasmusicas.modelos.Musica;
import br.com.alura.minhasmusicas.modelos.Podcast;
import br.com.alura.minhasmusicas.modelos.Preferidos;

public class Main {
    public static void main(String[] args) {
        Musica minhaMusica = new Musica();
        minhaMusica.setTituloAudio("Decipher Me");
        minhaMusica.setArtista("Diary of Dreams");
        minhaMusica.setGenero("Dark wave");
        minhaMusica.setNomeAlbum("Hell in Eden");

        for (int i = 0; i < 1000; i++){
            minhaMusica.reproduz();
        }

        for (int i = 0; i < 5000; i++){
            minhaMusica.curte();
        }

        Podcast meuPodcast = new Podcast();
        meuPodcast.setTituloAudio("Quais os filmes perfeitos para tardes chuvosas");
        meuPodcast.setApresentador("Léo e Miguel");
        meuPodcast.setDescricao("Quais os melhores filmes para assistir em uma tarde chuvosa? E num sábado à noite? Hoje o TDAH bateu forte na turma e o Chama o Var virou bagunça.");

        for (int i = 0; i < 500; i++){
            meuPodcast.reproduz();
        }

        for (int i = 0; i < 100; i++){
            meuPodcast.curte();
        }

        Preferidos preferidos = new Preferidos();
        preferidos.inclui(minhaMusica);
        preferidos.inclui(meuPodcast);
    }
}