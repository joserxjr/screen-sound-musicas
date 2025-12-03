package br.com.alura.screen_sound_musicas.Service;


import br.com.alura.screen_sound_musicas.DTO.MusicaRequestDTO;
import br.com.alura.screen_sound_musicas.DTO.MusicaResponseDTO;
import br.com.alura.screen_sound_musicas.Model.Artista;
import br.com.alura.screen_sound_musicas.Model.Musica;
import br.com.alura.screen_sound_musicas.Repository.ArtistaRepository;
import br.com.alura.screen_sound_musicas.Repository.MusicaRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MusicaService {

    private final  MusicaRepository musicaRepository;
    private final ArtistaRepository artistaRepository;

    @Transactional
    public MusicaResponseDTO criarMusica(MusicaRequestDTO dto){

        Artista artista = artistaRepository.findById(dto.artistId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Artista não encontrado com o ID: " + dto.artistId()
                ));

        if (musicaRepository.existsByTituloIgnoreCaseAndArtista((dto.titulo()), artista)) {
            throw new IllegalArgumentException(
                    "Este artista já possui uma música com o título: " + dto.titulo()
            );
        }

        Musica musica = new Musica(dto.titulo(), dto.album(), dto.ano(), artista);

        musicaRepository.save(musica);

        return MusicaResponseDTO.musicaFromEntity(musica);
    }

    @Transactional
    public List<MusicaResponseDTO> buscarPorNome (String nome){

       return    musicaRepository.findByTituloIgnoreCase(nome)
                .stream()
                .map(MusicaResponseDTO::musicaFromEntity)
                .collect(Collectors.toList());

    }

    @Transactional
    public List<MusicaResponseDTO> listarTodos() {

    return musicaRepository.findAll().stream().map(MusicaResponseDTO::musicaFromEntity).collect(Collectors.toList());

    }

    @Transactional
    public void deletarArtista(Long id) {

       if(!artistaRepository.existsById(id)){
           throw new ResourceNotFoundException("Artista não encontrado com o ID:" + id);
       }
        artistaRepository.deleteById(id);

    }







}
