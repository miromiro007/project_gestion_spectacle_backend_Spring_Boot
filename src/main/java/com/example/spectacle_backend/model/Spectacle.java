package com.example.spectacle_backend.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Spectacle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;
    private LocalDate date; // Changé en LocalDate
    private LocalTime heureDebut; // Changé en LocalTime
    private String description;
    private String photoUrl;
    private String lienWeb;

    @OneToMany(mappedBy = "spectacle", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonBackReference
    private List<Reservation> reservations;

    @ManyToOne
    @JoinColumn(name = "lieu_id")
    @JsonManagedReference
    private Lieu lieu;

    @ManyToMany
    @JoinTable(
            name = "spectacle_artiste",
            joinColumns = @JoinColumn(name = "spectacle_id"),
            inverseJoinColumns = @JoinColumn(name = "artiste_id")
    )
    @JsonManagedReference
    private List<Artiste> artistes;

    private Long disponibilite; // Changé en Long pour cohérence avec count
    @Column(name = "prix")
    private Double prix;
}
