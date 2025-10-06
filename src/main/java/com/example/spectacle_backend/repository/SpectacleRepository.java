package com.example.spectacle_backend.repository;

import com.example.spectacle_backend.model.Artiste;
import com.example.spectacle_backend.model.Spectacle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface SpectacleRepository extends JpaRepository<Spectacle, Long> {
    List<Spectacle> findByTitreContaining(String titre);
    List<Spectacle> findByDate(LocalDate date);

    @Query("SELECT s FROM Spectacle s WHERE " +
            "(:titre IS NULL OR s.titre LIKE %:titre%) AND " +
            "(:date IS NULL OR s.date = :date) AND " +
            "(:heureDebut IS NULL OR s.heureDebut = :heureDebut) AND " +
            "(:ville IS NULL OR s.lieu.ville LIKE %:ville%) AND " +
            "(:disponibilite IS NULL OR s.disponibilite >= :disponibilite)")
    List<Spectacle> findByCriteria(
            @Param("titre") String titre,
            @Param("date") LocalDate date,
            @Param("heureDebut") LocalTime heureDebut,
            @Param("ville") String ville,
            @Param("disponibilite") Long disponibilite
    );

    List<Spectacle> findByLieuId(Long lieuId);
    boolean existsByTitreAndDate(String titre, LocalDate date);
}