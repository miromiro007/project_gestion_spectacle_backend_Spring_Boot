package com.example.spectacle_backend.repository;

import com.example.spectacle_backend.model.Lieu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface LieuRepository extends JpaRepository<Lieu, Long> {
    List<Lieu> findByNomContainingIgnoreCase(String nom);
    List<Lieu> findByVille(String ville);
    List<Lieu> findByVilleIgnoreCase(String ville);

    @Query("SELECT l FROM Lieu l WHERE l.latitude BETWEEN :latMin AND :latMax AND l.longitude BETWEEN :longMin AND :longMax")
    List<Lieu> findByCoordinatesRange(
            @Param("latMin") Double latMin,
            @Param("latMax") Double latMax,
            @Param("longMin") Double longMin,
            @Param("longMax") Double longMax
    );

    @Query("SELECT DISTINCT s.lieu FROM Spectacle s WHERE s.date = :date")
    List<Lieu> findLieuxWithSpectaclesOnDate(@Param("date") LocalDate date);

    boolean existsByNomAndAdresse(String nom, String adresse);
    boolean existsByLatitudeAndLongitude(Double latitude, Double longitude);
}