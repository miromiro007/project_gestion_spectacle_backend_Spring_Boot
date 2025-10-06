package com.example.spectacle_backend.controller;

import com.example.spectacle_backend.model.Lieu;
import com.example.spectacle_backend.service.LieuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/lieux")
public class LieuController {
    @Autowired
    private LieuService lieuService;

    @GetMapping
    public List<Lieu> getAllLieux() {
        return lieuService.getAllLieux();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Lieu> getLieuById(@PathVariable Long id) {
        return lieuService.getLieuById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/search/nom")
    public List<Lieu> searchLieuxByNom(@RequestParam String nom) {
        return lieuService.searchLieuxByNom(nom);
    }

    @GetMapping("/search/ville")
    public List<Lieu> getLieuxByVille(@RequestParam String ville) {
        return lieuService.getLieuxByVille(ville);
    }

    @GetMapping("/search/coordinates")
    public List<Lieu> getLieuxByCoordinatesRange(
            @RequestParam Double latMin,
            @RequestParam Double latMax,
            @RequestParam Double longMin,
            @RequestParam Double longMax) {
        return lieuService.getLieuxByCoordinatesRange(latMin, latMax, longMin, longMax);
    }

    @GetMapping("/spectacles/date")
    public List<Lieu> getLieuxWithSpectaclesOnDate(@RequestParam LocalDate date) {
        return lieuService.getLieuxWithSpectaclesOnDate(date);
    }

    @PostMapping
    public ResponseEntity<Lieu> createLieu(@RequestBody Lieu lieu) {
        return ResponseEntity.ok(lieuService.createLieu(lieu));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Lieu> updateLieu(@PathVariable Long id, @RequestBody Lieu lieu) {
        return ResponseEntity.ok(lieuService.updateLieu(id, lieu));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLieu(@PathVariable Long id) {
        lieuService.deleteLieu(id);
        return ResponseEntity.noContent().build();
    }
}