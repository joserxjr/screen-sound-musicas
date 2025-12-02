package br.com.alura.screen_sound_musicas.DTO;

public record MusicaRequestDTO(
        String titulo,
        String album,
        Integer ano,
        Long artistId,
        String nome
        )  {
}
