package br.com.alura.screen_sound_musicas.Service;

public class ResourceNotFoundException extends RuntimeException {


    public ResourceNotFoundException(String mensagem) {
        super(mensagem);
    }

    public ResourceNotFoundException(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }



}
