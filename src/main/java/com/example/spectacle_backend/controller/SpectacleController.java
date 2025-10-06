package com.example.spectacle_backend.controller;

import com.example.spectacle_backend.model.Artiste;
import com.example.spectacle_backend.model.Spectacle;
import com.example.spectacle_backend.service.ArtisteService;
import com.example.spectacle_backend.service.SpectacleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;


@RestController
@RequestMapping("/spectacles")
public class SpectacleController {
    @Autowired
    private SpectacleService spectacleService;
    @Autowired
    private ArtisteService artisteService;

    @GetMapping
    public List<Spectacle> getAllSpectacles() {
        return spectacleService.getAllSpectacles();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Spectacle> getSpectacleById(@PathVariable Long id) {
        return spectacleService.getSpectacleById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search/titre")
    public List<Spectacle> searchSpectaclesByTitre(@RequestParam String titre) {
        return spectacleService.searchSpectaclesByTitre(titre);
    }

    @GetMapping("/search/date")
    public List<Spectacle> getSpectaclesByDate(@RequestParam LocalDate date) {
        return spectacleService.getSpectaclesByDate(date);
    }

    @GetMapping("/search")
    public List<Spectacle> searchSpectacles(
            @RequestParam(required = false) String titre,
            @RequestParam(required = false) LocalDate date,
            @RequestParam(required = false) LocalTime heureDebut,
            @RequestParam(required = false) String ville,
            @RequestParam(required = false) Long disponibilite) {
        return spectacleService.searchSpectacles(titre, date, heureDebut, ville, disponibilite);
    }

    @GetMapping("/lieu/{lieuId}")
    public List<Spectacle> getSpectaclesByLieu(@PathVariable Long lieuId) {
        return spectacleService.getSpectaclesByLieu(lieuId);
    }

    @GetMapping("/{spectacleId}/artistes")
    public List<Artiste> getArtistesBySpectacleId(@PathVariable Long spectacleId) {
        return artisteService.getArtistesBySpectacleId(spectacleId);
    }

    @PostMapping
    public ResponseEntity<Spectacle> createSpectacle(@RequestBody Spectacle spectacle) {
        return ResponseEntity.ok(spectacleService.createSpectacle(spectacle));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Spectacle> updateSpectacle(@PathVariable Long id, @RequestBody Spectacle spectacle) {
        return ResponseEntity.ok(spectacleService.updateSpectacle(id, spectacle));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSpectacle(@PathVariable Long id) {
        spectacleService.deleteSpectacle(id);
        return ResponseEntity.noContent().build();
    }
}