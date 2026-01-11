package com.pratice.Praticing.SQL;

import com.pratice.Praticing.SQL.main.Main;
import com.pratice.Praticing.SQL.repository.ArtistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PraticingSqlApplication implements CommandLineRunner {

	@Autowired
	private ArtistRepository repository;


	public static void main(String[] args) {
		SpringApplication.run(PraticingSqlApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Main main = new Main(repository);
		main.MenuDisplay();
	}
}
