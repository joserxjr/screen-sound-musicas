package br.com.alura.screen_sound_musicas.Controller;



import br.com.alura.screen_sound_musicas.DTO.MusicaRequestDTO;
import br.com.alura.screen_sound_musicas.DTO.MusicaResponseDTO;
import br.com.alura.screen_sound_musicas.Service.MusicaService;
import br.com.alura.screen_sound_musicas.Service.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/musicas")
@RequiredArgsConstructor


public class MusicaController {


    private final MusicaService musicaService;

    @PostMapping
    public ResponseEntity<MusicaResponseDTO> criarMusica(@RequestBody MusicaRequestDTO dto){

        try {
            MusicaResponseDTO resposta = musicaService.criarMusica(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(resposta);
        }
        catch (IllegalArgumentException e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        catch (ResourceNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

    }


    @GetMapping
    public ResponseEntity<List<MusicaResponseDTO>> listarTodos(){
        List<MusicaResponseDTO> musicas = musicaService.listarTodos();
        return ResponseEntity.ok(musicas);

    }

    @GetMapping("/artista/{artistaNome}")
    public ResponseEntity<List<MusicaResponseDTO>> buscarPorNome(@RequestParam String nome){
        List<MusicaResponseDTO> musicas = musicaService.buscarPorNome(nome);

        if (musicas.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.ok(musicas);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarArtista(@PathVariable Long id){

        try {
            musicaService.deletarArtista(id);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        catch (ResourceNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }


    }


}
