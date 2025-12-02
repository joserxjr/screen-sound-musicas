package br.com.alura.screen_sound_musicas.DTO;

import br.com.alura.screen_sound_musicas.Model.Artista;
import br.com.alura.screen_sound_musicas.Model.TipoArtista;

public record ArtistaResponseDTO(
     Long id,
     String nome,
     TipoArtista tipo,
     Integer quantidadeMusicas
    ) {


    public static ArtistaResponseDTO artistaFromEntity(Artista artista) {
        return new ArtistaResponseDTO(
                artista.getId(),
                artista.getNome(),
                artista.getTipo(),
                artista.getMusicas() != null ? artista.getMusicas().size() : 0
        );

    }
    public static ArtistaResponseDTO artistaFromRequest(ArtistaRequestDTO request) {
        return new ArtistaResponseDTO(null, request.nome(), request.tipo(), 0);
    }
}

