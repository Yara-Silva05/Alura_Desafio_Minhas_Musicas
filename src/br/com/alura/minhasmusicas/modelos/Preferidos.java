package br.com.alura.minhasmusicas.modelos;

public class Preferidos {
    public void inclui(Audio audio){
        if (audio.getClassificacao() >= 9) {
            System.out.println(audio.getTituloAudio() + " Está entre os mais tops do momento!");
        } else {
            System.out.println(audio.getTituloAudio() + " Está entre os curtidos da galera");
        }
    }
}
