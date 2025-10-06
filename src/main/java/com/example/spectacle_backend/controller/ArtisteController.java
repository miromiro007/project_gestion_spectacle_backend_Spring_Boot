package com.example.spectacle_backend.controller;

import com.example.spectacle_backend.model.Artiste;
import com.example.spectacle_backend.service.ArtisteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/artistes")
public class ArtisteController {
    @Autowired
    private ArtisteService artisteService;

    @GetMapping
    public List<Artiste> getAllArtistes() {
        return artisteService.getAllArtistes();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Artiste> getArtisteById(@PathVariable Long id) {
        return artisteService.getArtisteById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search/nom")
    public List<Artiste> searchArtistesByNom(@RequestParam String nom) {
        return artisteService.searchArtistesByNom(nom);
    }

    @GetMapping("/spectacle/{spectacleId}")
    public List<Artiste> getArtistesBySpectacleId(@PathVariable Long spectacleId) {
        return artisteService.getArtistesBySpectacleId(spectacleId);
    }

    @PostMapping
    public ResponseEntity<Artiste> createArtiste(@RequestBody Artiste artiste) {
        return ResponseEntity.ok(artisteService.createArtiste(artiste));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Artiste> updateArtiste(@PathVariable Long id, @RequestBody Artiste artiste) {
        return ResponseEntity.ok(artisteService.updateArtiste(id, artiste));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArtiste(@PathVariable Long id) {
        artisteService.deleteArtiste(id);
        return ResponseEntity.noContent().build();
    }
}