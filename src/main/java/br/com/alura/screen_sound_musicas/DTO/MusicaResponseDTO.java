package br.com.alura.screen_sound_musicas.DTO;

import br.com.alura.screen_sound_musicas.Model.Musica;

public record MusicaResponseDTO(
        Long id,
        String titulo,
        String album,
        Integer ano,
        Long artista_id,
        String artistaNome
        ) {

    public static MusicaResponseDTO musicaFromEntity(Musica musica) {
    return new MusicaResponseDTO(
                musica.getId(),
                musica.getTitulo(),
                musica.getAlbum(),
                musica.getAno(),
                musica.getArtista() != null ? musica.getArtista().getId() : null ,
                musica.getArtista() != null ? musica.getArtista().getNome() : "Desconhecido"
        );
    }

    public static MusicaResponseDTO musicaFromRequest(MusicaRequestDTO request){
        return new MusicaResponseDTO(null, request.titulo(), request.album(), request.ano(), request.artistId(), request.nome());
    }


}




