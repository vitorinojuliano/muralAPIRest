package br.ufscar.dc.dsw.mural;

import br.ufscar.dc.dsw.mural.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RequiredArgsConstructor
@Slf4j
public class MuralApplication implements CommandLineRunner {

	private final UserService userService;

	public static void main(String[] args) {
		SpringApplication.run(MuralApplication.class, args);
	}

	@Override
	public void run(String... args) {
		if (userService.count() == 0) {
			log.info("Criando usuários padrão...");
			userService.save("admin", "admin", "ADMIN");
			userService.save("user", "user", "USER");
			log.info("Usuários padrão criados com sucesso!");
		}
	}
}