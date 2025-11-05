package com.example.Tp11Rest.repositories;

import com.example.Tp11Rest.entities.TypeCompte;
import jakarta.websocket.server.PathParam;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.example.Tp11Rest.entities.Compte;
import org.springframework.data.rest.core.annotation.RestResource;

import java.util.List;

@RepositoryRestResource(path = "comptes", collectionResourceRel = "comptes", itemResourceRel = "compte")
public interface CompteRepository extends JpaRepository<Compte, Long> {
    @RestResource(path="/byType")
    public List<Compte> findByType(@PathParam("t") TypeCompte type);
}