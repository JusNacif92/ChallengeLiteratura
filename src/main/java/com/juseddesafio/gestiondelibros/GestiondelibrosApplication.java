package com.juseddesafio.gestiondelibros;

import com.juseddesafio.gestiondelibros.principal.Principal;
import com.juseddesafio.gestiondelibros.repositorio.IAutorRepository;
import com.juseddesafio.gestiondelibros.repositorio.ILibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GestiondelibrosApplication implements CommandLineRunner {

	@Autowired
	private Principal principal;

	public static void main(String[] args) {

		SpringApplication.run(GestiondelibrosApplication.class, args);
	}


	@Override
	public void run(String... args) throws Exception {
		principal.mostrarMenu();


	}
}