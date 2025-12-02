package br.com.alura.screen_sound_musicas.Repository;


import br.com.alura.screen_sound_musicas.Model.Artista;
import br.com.alura.screen_sound_musicas.Model.Musica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MusicaRepository extends JpaRepository<Musica, Long> {

    Optional<Musica> findByTitulo(String titulo);

    List<Musica> findByTituloIgnoreCase(String titulo);


    boolean existsByTituloIgnoreCaseAndArtista(String titulo, Artista artista);
}
