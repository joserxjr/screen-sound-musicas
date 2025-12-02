package br.com.alura.screen_sound_musicas.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "musicas")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Musica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titulo;
    private String album;
    private Integer ano;
    @ManyToOne
    @JoinColumn(name = "artista_id")
    private Artista artista;


    public Musica(String titulo, String album, Integer ano, Artista artista) {
        this.titulo = titulo;
        this.album = album;
        this.ano = ano;
        this.artista = artista;
    }

}
