package br.com.alura.screen_sound_musicas.Service;

import br.com.alura.screen_sound_musicas.DTO.ArtistaRequestDTO;
import br.com.alura.screen_sound_musicas.DTO.ArtistaResponseDTO;
import br.com.alura.screen_sound_musicas.Model.Artista;
import br.com.alura.screen_sound_musicas.Repository.ArtistaRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ArtistaService {

    private final ArtistaRepository artistaRepository;

    @Transactional
    public ArtistaResponseDTO criarArtista(ArtistaRequestDTO dto) {
        if (artistaRepository.existsByNomeIgnoreCase(dto.nome())) {
            throw new IllegalArgumentException(
                    "Já existe um artista cadastrado com o nome: " + dto.nome()
            );
        }

        Artista artista =new Artista();
        artista.setNome(dto.nome());
        artista.setTipo(dto.tipo());

        artistaRepository.save(artista);

        return new ArtistaResponseDTO(artista.getId(),artista.getNome(), artista.getTipo(), artista.getMusicas().size());
    }

    @Transactional
    public List<ArtistaResponseDTO> buscarPorNome (String nome){
    return artistaRepository.findByNomeContainingIgnoreCase(nome)
            .stream()
            .map(ArtistaResponseDTO::artistaFromEntity)
            .collect(Collectors.toList());
    }

    @Transactional
    public List<ArtistaResponseDTO> listarTodos() {
        return artistaRepository.findAll().stream()
                .map(ArtistaResponseDTO::artistaFromEntity)
                .collect(Collectors.toList());
    }


    @Transactional
    public void deletarArtista(Long id) {

        if (!artistaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Artista não encontrado com o ID: " + id);
        }


        artistaRepository.deleteById(id);
    }





}


