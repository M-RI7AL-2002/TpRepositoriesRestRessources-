package com.example.Tp11Rest;

import com.example.Tp11Rest.entities.Client;
import com.example.Tp11Rest.entities.Compte;
import com.example.Tp11Rest.entities.TypeCompte;
import com.example.Tp11Rest.repositories.ClientRepository;
import com.example.Tp11Rest.repositories.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.rest.core.config.RepositoryRestConfiguration;

import java.util.Date;

@SpringBootApplication
public class Tp11Rest2Application {

	public static void main(String[] args) {
		SpringApplication.run(Tp11Rest2Application.class, args);
	}


    @Bean
    CommandLineRunner start(CompteRepository compteRepository, ClientRepository clientRepository, RepositoryRestConfiguration restConfiguration){
        return args -> {
            restConfiguration.exposeIdsFor(Compte.class);

            Client c1 = new Client(null,"amal",null,null);
            Client c2 = new Client(null,"Mohamed",null,null);
            clientRepository.save(c1);
            clientRepository.save(c2);

            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE, c1));
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.COURANT, c1));
            compteRepository.save(new Compte(null, Math.random() * 9000, new Date(), TypeCompte.EPARGNE, c2));

            compteRepository.findAll().forEach(c -> {
                System.out.println(c.toString());
            });
        };
    }

}
