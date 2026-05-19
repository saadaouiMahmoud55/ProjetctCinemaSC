package com.example.demo.dsi21.model;
 
import jakarta.persistence.*;
 
@Entity
@Table(name = "detail_film")
public class DetailFilm {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    private String affiche;
    private String langue;
 
    @Column(length = 1000)
    private String synopsis;
 
    // Relation 1-1 avec Film (côté propriétaire)
    @OneToOne
    @JoinColumn(name = "film_id")
    private Film film;
 
    // ─── Constructeurs ───────────────────────────────
    public DetailFilm() {}
 
    public DetailFilm(String affiche, String langue, String synopsis, Film film) {
        this.affiche = affiche;
        this.langue = langue;
        this.synopsis = synopsis;
        this.film = film;
    }
 
    // ─── Getters & Setters ───────────────────────────
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
 
    public String getAffiche() { return affiche; }
    public void setAffiche(String affiche) { this.affiche = affiche; }
 
    public String getLangue() { return langue; }
    public void setLangue(String langue) { this.langue = langue; }
 
    public String getSynopsis() { return synopsis; }
    public void setSynopsis(String synopsis) { this.synopsis = synopsis; }
 
    public Film getFilm() { return film; }
    public void setFilm(Film film) { this.film = film; }
}