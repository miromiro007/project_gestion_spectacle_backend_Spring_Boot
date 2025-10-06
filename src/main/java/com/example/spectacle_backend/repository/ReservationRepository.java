package com.example.spectacle_backend.repository;

import com.example.spectacle_backend.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByClientId(Long clientId);
    List<Reservation> findBySpectacleId(Long spectacleId);
    List<Reservation> findByStatut(String statut);
    List<Reservation> findByDateReservation(LocalDate dateReservation);

    @Query("SELECT COUNT(r) FROM Reservation r WHERE r.spectacle.id = :spectacleId AND r.statut = 'CONFIRMEE'")
    Long countConfirmedReservationsBySpectacleId(@Param("spectacleId") Long spectacleId);

    boolean existsByClientIdAndSpectacleId(Long clientId, Long spectacleId);
}