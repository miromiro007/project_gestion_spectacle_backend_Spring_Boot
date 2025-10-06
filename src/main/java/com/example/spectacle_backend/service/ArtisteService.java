package com.example.spectacle_backend.service;

import com.example.spectacle_backend.model.Artiste;
import com.example.spectacle_backend.repository.ArtisteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ArtisteService {
    @Autowired
    private ArtisteRepository artisteRepository;

    public List<Artiste> getAllArtistes() {
        return artisteRepository.findAll();
    }

    public Optional<Artiste> getArtisteById(Long id) {
        return artisteRepository.findById(id);
    }

    public List<Artiste> searchArtistesByNom(String nom) {
        return artisteRepository.findByNomContaining(nom);
    }

    public List<Artiste> getArtistesBySpectacleId(Long spectacleId) {
        return artisteRepository.findBySpectacleId(spectacleId);
    }

    public Artiste createArtiste(Artiste artiste) {
        if (artisteRepository.existsByNom(artiste.getNom())) {
            throw new RuntimeException("Un artiste avec ce nom existe déjà.");
        }
        return artisteRepository.save(artiste);
    }

    public Artiste updateArtiste(Long id, Artiste updatedArtiste) {
        Artiste artiste = artisteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Artiste non trouvé"));
        artiste.setNom(updatedArtiste.getNom());
        artiste.setBiographie(updatedArtiste.getBiographie());
        artiste.setPhotoUrl(updatedArtiste.getPhotoUrl());
        return artisteRepository.save(artiste);
    }

    public void deleteArtiste(Long id) {
        if (!artisteRepository.existsById(id)) {
            throw new RuntimeException("Artiste non trouvé.");
        }
        artisteRepository.deleteById(id);
    }
}