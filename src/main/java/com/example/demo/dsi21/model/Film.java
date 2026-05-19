package com.example.demo.dsi21.model;
 
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
 
@Entity
@Table(name = "films")
public class Film {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    private String titre;
    private int annee;
    private int duree;
    private String genre;
    private String realisateur;
 
    // Relation 1-1 avec DetailFilm
    @OneToOne(mappedBy = "film", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore  // évite la boucle infinie JSON
    private DetailFilm detailFilm;
 
    // ─── Constructeurs ───────────────────────────────
    public Film() {}
 
    public Film(String titre, int annee, int duree, String genre, String realisateur) {
        this.titre = titre;
        this.annee = annee;
        this.duree = duree;
        this.genre = genre;
        this.realisateur = realisateur;
    }
 
    // ─── Getters & Setters ───────────────────────────
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
 
    public String getTitre() { return titre; }
    public void setTitre(String titre) { this.titre = titre; }
 
    public int getAnnee() { return annee; }
    public void setAnnee(int annee) { this.annee = annee; }
 
    public int getDuree() { return duree; }
    public void setDuree(int duree) { this.duree = duree; }
 
    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }
 
    public String getRealisateur() { return realisateur; }
    public void setRealisateur(String realisateur) { this.realisateur = realisateur; }
 
    public DetailFilm getDetailFilm() { return detailFilm; }
    public void setDetailFilm(DetailFilm detailFilm) { this.detailFilm = detailFilm; }
}