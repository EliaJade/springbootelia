package es.cursojava.springbootelia;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
//@EntityScan("es.cursojava.springbootelia.carreracaballos.pojos")
//@EnableJpaRepositories("es.cursojava.springbootelia.carreracaballos.repositories")

public class SpringbooteliaApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbooteliaApplication.class, args);
	}

}
