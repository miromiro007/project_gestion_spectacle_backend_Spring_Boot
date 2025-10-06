package com.example.spectacle_backend.service;

import com.example.spectacle_backend.model.Client;
import com.example.spectacle_backend.model.Reservation;
import com.example.spectacle_backend.model.Spectacle;
import com.example.spectacle_backend.repository.ClientRepository;
import com.example.spectacle_backend.repository.ReservationRepository;
import com.example.spectacle_backend.repository.SpectacleRepository;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;


@Service
public class ReservationService {
    @Autowired
    private ReservationRepository reservationRepository;
    @Autowired
    private SpectacleRepository spectacleRepository;
    @Autowired
    private JavaMailSender mailSender;

    public List<Reservation> getAllReservations() {
        return reservationRepository.findAll();
    }

    public Optional<Reservation> getReservationById(Long id) {
        return reservationRepository.findById(id);
    }

    public List<Reservation> getReservationsByClientId(Long clientId) {
        return reservationRepository.findByClientId(clientId);
    }

    public List<Reservation> getReservationsBySpectacleId(Long spectacleId) {
        return reservationRepository.findBySpectacleId(spectacleId);
    }

    public List<Reservation> getReservationsByStatut(String statut) {
        return reservationRepository.findByStatut(statut);
    }

    public Reservation createReservation(Reservation reservation) {
        if (reservationRepository.existsByClientIdAndSpectacleId(
                reservation.getClient().getId(), reservation.getSpectacle().getId())) {
            throw new RuntimeException("Ce client a déjà une réservation pour ce spectacle.");
        }

        Spectacle spectacle = spectacleRepository.findById(reservation.getSpectacle().getId())
                .orElseThrow(() -> new RuntimeException("Spectacle non trouvé."));
        if (spectacle.getDisponibilite() <= 0) {
            throw new RuntimeException("Aucune place disponible.");
        }
        spectacle.setDisponibilite(spectacle.getDisponibilite() - 1);
        spectacleRepository.save(spectacle);

        reservation.setStatut("CONFIRMEE");
        Reservation savedReservation = reservationRepository.save(reservation);

        try {
            sendConfirmationEmail(savedReservation.getClient().getEmail(), savedReservation);
        } catch (MessagingException e) {
            throw new RuntimeException("Erreur lors de l'envoi de l'email : " + e.getMessage());
        }

        return savedReservation;
    }

    public Reservation updateReservation(Long id, Reservation updatedReservation) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Réservation non trouvée."));
        reservation.setSpectacle(updatedReservation.getSpectacle());
        reservation.setClient(updatedReservation.getClient());
        reservation.setDateReservation(updatedReservation.getDateReservation());
        reservation.setStatut(updatedReservation.getStatut());
        return reservationRepository.save(reservation);
    }

    public void cancelReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Réservation non trouvée."));
        if ("ANNULEE".equals(reservation.getStatut())) {
            throw new RuntimeException("Réservation déjà annulée.");
        }
        reservation.setStatut("ANNULEE");
        Spectacle spectacle = reservation.getSpectacle();
        spectacle.setDisponibilite(spectacle.getDisponibilite() + 1);
        spectacleRepository.save(spectacle);
        reservationRepository.save(reservation);
    }

    public void deleteReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Réservation non trouvée."));
        Spectacle spectacle = reservation.getSpectacle();
        if ("CONFIRMEE".equals(reservation.getStatut())) {
            spectacle.setDisponibilite(spectacle.getDisponibilite() + 1);
            spectacleRepository.save(spectacle);
        }
        reservationRepository.deleteById(id);
    }

    public Long getConfirmedReservationsCount(Long spectacleId) {
        return reservationRepository.countConfirmedReservationsBySpectacleId(spectacleId);
    }

    private void sendConfirmationEmail(String toEmail, Reservation reservation) throws MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
        helper.setTo(toEmail);
        helper.setSubject("Confirmation de votre réservation");
        helper.setText("<h1>Réservation confirmée</h1>" +
                        "<p>Votre réservation pour <strong>" + reservation.getSpectacle().getTitre() + "</strong> " +
                        "le " + reservation.getSpectacle().getDate() + " à " + reservation.getSpectacle().getHeureDebut() +
                        " est confirmée.</p>" +
                        "<p>Prix: " + (reservation.getSpectacle().getPrix() != null ? reservation.getSpectacle().getPrix() + "€" : "Non spécifié") + "</p>",
                true);
        helper.setFrom("medamir071@gmail.com");
        mailSender.send(message);
    }
}