package com.example.spectacle_backend.repository;


import com.example.spectacle_backend.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    // Recherche basique
    Optional<Client> findByEmail(String email);
    List<Client> findByNomContainingIgnoreCase(String nom);

    // Authentification
    Optional<Client> findByEmailAndMotDePasse(String email, String motDePasse);

    // Vérification d'existence
    boolean existsByEmail(String email);
    boolean existsByEmailOrTelephone(String email, String telephone);

    List<Client> findByNomContaining(String nom);
}
