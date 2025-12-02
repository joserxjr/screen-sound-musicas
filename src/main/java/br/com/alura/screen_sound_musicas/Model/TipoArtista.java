package br.com.alura.screen_sound_musicas.Model;

public enum TipoArtista {
    SOLO ("Solo"),
    DUPLA ("Dupla"),
    GRUPO ("Grupo");

    private final String descricao;


    TipoArtista(String descricao) {
        this.descricao = descricao;
    }


    public static TipoArtista fromString(String texto) {
        for (TipoArtista tipo : TipoArtista.values()) {
            if (tipo.descricao.equalsIgnoreCase(texto)) {
                return tipo;

            }

        }
        throw new IllegalArgumentException("Nenhum tipo encontrado para: " + texto);
    }


}
