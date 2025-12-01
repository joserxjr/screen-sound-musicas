package Service;


import DTO.MusicaRequestDTO;
import DTO.MusicaResponseDTO;
import Model.Artista;
import Model.Musica;
import Repository.ArtistaRepository;
import Repository.MusicaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MusicaService {

    private final  MusicaRepository musicaRepository;
    private final ArtistaRepository artistaRepository;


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

        Musica musica = new Musica(null, dto.album(), dto.ano(), dto.)


        return null;
    }









}
