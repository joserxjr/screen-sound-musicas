package br.com.alura.screen_sound_musicas.Controller;


import br.com.alura.screen_sound_musicas.DTO.ArtistaRequestDTO;
import br.com.alura.screen_sound_musicas.DTO.ArtistaResponseDTO;
import br.com.alura.screen_sound_musicas.Service.ArtistaService;
import br.com.alura.screen_sound_musicas.Service.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/artistas")
@RequiredArgsConstructor

public class ArtistaController {

    private final ArtistaService artistaService;


    @PostMapping
    public ResponseEntity<ArtistaResponseDTO> criarArtista(@RequestBody ArtistaRequestDTO dto) {
        try {
            ArtistaResponseDTO resposta = artistaService.criarArtista(dto);
            return ResponseEntity
                    .status(HttpStatus.CREATED)  // 201 Created
                    .body(resposta);

        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)  // 400 Bad Request
                    .build();
        }
    }


    @GetMapping
    public ResponseEntity<List<ArtistaResponseDTO>> listarTodos() {
        List<ArtistaResponseDTO> artistas = artistaService.listarTodos();
        return ResponseEntity.ok(artistas);  // 200 OK
    }


    @GetMapping("/buscar")
    public ResponseEntity<List<ArtistaResponseDTO>> buscarPorNome(@RequestParam String nome) {
        List<ArtistaResponseDTO> artistas = artistaService.buscarPorNome(nome);

        if (artistas.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)  // 404 Not Found
                    .build();
        }

        return ResponseEntity.ok(artistas);  // 200 OK
    }


    // ============================================
    // 4. DELETAR ARTISTA
    // DELETE /api/artistas/1
    // ============================================
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarArtista(@PathVariable Long id) {
        try {
            artistaService.deletarArtista(id);
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)  // 204 No Content
                    .build();

        } catch (ResourceNotFoundException e) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)  // 404 Not Found
                    .build();
        }
    }




}
