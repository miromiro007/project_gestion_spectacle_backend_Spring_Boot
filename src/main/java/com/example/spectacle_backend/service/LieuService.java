package com.example.spectacle_backend.service;

import com.example.spectacle_backend.model.Lieu;
import com.example.spectacle_backend.repository.LieuRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class LieuService {
    @Autowired
    private LieuRepository lieuRepository;

    public List<Lieu> getAllLieux() {
        return lieuRepository.findAll();
    }

    public Optional<Lieu> getLieuById(Long id) {
        return lieuRepository.findById(id);
    }

    public List<Lieu> searchLieuxByNom(String nom) {
        return lieuRepository.findByNomContainingIgnoreCase(nom);
    }

    public List<Lieu> getLieuxByCoordinatesRange(Double latMin, Double latMax, Double longMin, Double longMax) {
        return lieuRepository.findByCoordinatesRange(latMin, latMax, longMin, longMax);
    }

    public Lieu createLieu(Lieu lieu) {
        if (lieuRepository.existsByNomAndAdresse(lieu.getNom(), lieu.getAdresse())) {
            throw new RuntimeException("Ce lieu existe déjà avec ce nom et cette adresse.");
        }
        return lieuRepository.save(lieu);
    }

    public Lieu updateLieu(Long id, Lieu updatedLieu) {
        Lieu lieu = lieuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lieu non trouvé."));
        lieu.setNom(updatedLieu.getNom());
        lieu.setAdresse(updatedLieu.getAdresse());
        lieu.setVille(updatedLieu.getVille());
        lieu.setLatitude(updatedLieu.getLatitude());
        lieu.setLongitude(updatedLieu.getLongitude());
        return lieuRepository.save(lieu);
    }

    public void deleteLieu(Long id) {
        if (!lieuRepository.existsById(id)) {
            throw new RuntimeException("Lieu non trouvé.");
        }
        lieuRepository.deleteById(id);
    }

    public List<Lieu> getLieuxByVille(String ville) {
        return lieuRepository.findByVille(ville);
    }

    public List<Lieu> getLieuxWithSpectaclesOnDate(LocalDate date) {
        return lieuRepository.findLieuxWithSpectaclesOnDate(date);
    }
}