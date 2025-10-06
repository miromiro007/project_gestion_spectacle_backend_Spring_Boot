package com.example.spectacle_backend.repository;

import com.example.spectacle_backend.model.Artiste;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ArtisteRepository extends JpaRepository<Artiste, Long> {
    List<Artiste> findByNomContaining(String nom);

    @Query("SELECT a FROM Artiste a JOIN a.spectacles s WHERE s.id = :spectacleId")
    List<Artiste> findBySpectacleId(@Param("spectacleId") Long spectacleId);

    boolean existsByNom(String nom);
}


