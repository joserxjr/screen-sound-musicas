package DTO;

public record MusicaRequestDTO(
        String titulo,
        String album,
        Integer ano,
        Long artistId,
        String nome
        )  {
}
