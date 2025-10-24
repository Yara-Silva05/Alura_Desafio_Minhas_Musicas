package br.com.alura.minhasmusicas.modelos;

public class Musica extends Audio{
    private String nomeAlbum;
    private String artista;
    private String genero;

    public String getNomeAlbum() {
        return nomeAlbum;
    }

    public void setNomeAlbum(String nomeAlbum) {
        this.nomeAlbum = nomeAlbum;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    @Override
    public double getClassificacao() {
        if (this.getTotalReproducoes() > 2000){
            return 10;
        } else {
            return 8;
        }
    }
}
