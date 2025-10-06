package com.example.spectacle_backend.service;

import com.example.spectacle_backend.model.Artiste;
import com.example.spectacle_backend.model.Spectacle;
import com.example.spectacle_backend.repository.ArtisteRepository;
import com.example.spectacle_backend.repository.SpectacleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;


@Service
public class SpectacleService {
    @Autowired
    private SpectacleRepository spectacleRepository;

    public List<Spectacle> getAllSpectacles() {
        return spectacleRepository.findAll();
    }

    public Optional<Spectacle> getSpectacleById(Long id) {
        return spectacleRepository.findById(id);
    }

    public List<Spectacle> searchSpectaclesByTitre(String titre) {
        return spectacleRepository.findByTitreContaining(titre);
    }

    public List<Spectacle> getSpectaclesByDate(LocalDate date) {
        return spectacleRepository.findByDate(date);
    }

    public List<Spectacle> searchSpectacles(String titre, LocalDate date, LocalTime heureDebut, String ville, Long disponibilite) {
        return spectacleRepository.findByCriteria(titre, date, heureDebut, ville, disponibilite);
    }

    public List<Spectacle> getSpectaclesByLieu(Long lieuId) {
        return spectacleRepository.findByLieuId(lieuId);
    }

    public Spectacle createSpectacle(Spectacle spectacle) {
        if (spectacleRepository.existsByTitreAndDate(spectacle.getTitre(), spectacle.getDate())) {
            throw new RuntimeException("Un spectacle avec ce titre et cette date existe déjà.");
        }
        return spectacleRepository.save(spectacle);
    }

    public Spectacle updateSpectacle(Long id, Spectacle updatedSpectacle) {
        Spectacle spectacle = spectacleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Spectacle non trouvé."));
        spectacle.setTitre(updatedSpectacle.getTitre());
        spectacle.setDate(updatedSpectacle.getDate());
        spectacle.setHeureDebut(updatedSpectacle.getHeureDebut());
        spectacle.setDescription(updatedSpectacle.getDescription());
        spectacle.setPhotoUrl(updatedSpectacle.getPhotoUrl());
        spectacle.setLienWeb(updatedSpectacle.getLienWeb());
        spectacle.setLieu(updatedSpectacle.getLieu());
        spectacle.setArtistes(updatedSpectacle.getArtistes());
        spectacle.setDisponibilite(updatedSpectacle.getDisponibilite());
        spectacle.setPrix(updatedSpectacle.getPrix());
        return spectacleRepository.save(spectacle);
    }

    public void deleteSpectacle(Long id) {
        if (!spectacleRepository.existsById(id)) {
            throw new RuntimeException("Spectacle non trouvé.");
        }
        spectacleRepository.deleteById(id);
    }
}