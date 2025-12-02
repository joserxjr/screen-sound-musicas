package br.com.alura.screen_sound_musicas;


import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@ComponentScan(basePackages = {
        "br.com.alura.screen_sound_musicas",
        "Controller",
        "Service",
        "Repository",
        "Model",
        "DTO"
})
@EntityScan(basePackages = "br/com/alura/screen_sound_musicas/Model")
@EnableJpaRepositories(basePackages = "Repository")
public class Application implements CommandLineRunner {



	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        System.out.println("🎵 Screen Sound API está rodando!");
        System.out.println("📍 Acesse: http://localhost:8080/api");

    }
}
