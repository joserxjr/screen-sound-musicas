package DTO;

import Model.Artista;
import Model.TipoArtista;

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

