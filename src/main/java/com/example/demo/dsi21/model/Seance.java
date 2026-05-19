package com.example.demo.dsi21.model;
 
import jakarta.persistence.*;
 
@Entity
@Table(name = "seance")
public class Seance {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    private String dateSeance;
    private String heure;
    private int placesDisponibles;
 
    // Relation Many-to-One avec Film
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "film_id")
    private Film film;
 
    // Relation Many-to-One avec Salle
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "salle_id")
    private Salle salle;
 
    // ─── Constructeurs ───────────────────────────────
    public Seance() {}
 
    public Seance(String dateSeance, String heure, int placesDisponibles, Film film, Salle salle) {
        this.dateSeance = dateSeance;
        this.heure = heure;
        this.placesDisponibles = placesDisponibles;
        this.film = film;
        this.salle = salle;
    }
 
    // ─── Getters & Setters ───────────────────────────
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
 
    public String getDateSeance() { return dateSeance; }
    public void setDateSeance(String dateSeance) { this.dateSeance = dateSeance; }
 
    public String getHeure() { return heure; }
    public void setHeure(String heure) { this.heure = heure; }
 
    public int getPlacesDisponibles() { return placesDisponibles; }
    public void setPlacesDisponibles(int placesDisponibles) { this.placesDisponibles = placesDisponibles; }
 
    public Film getFilm() { return film; }
    public void setFilm(Film film) { this.film = film; }
 
    public Salle getSalle() { return salle; }
    public void setSalle(Salle salle) { this.salle = salle; }
}