package br.com.alura.screen_sound_musicas.Repository;


import br.com.alura.screen_sound_musicas.Model.Artista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ArtistaRepository extends JpaRepository<Artista, Long> {


    Optional<Artista> findByNomeIgnoreCase(String nome);

    List<Artista> findByNomeContainingIgnoreCase(String nome);

    boolean existsByNomeIgnoreCase(String nome);
}
