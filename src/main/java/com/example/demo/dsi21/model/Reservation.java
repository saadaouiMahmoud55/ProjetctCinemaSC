package com.example.demo.dsi21.model;
 
import jakarta.persistence.*;
 
@Entity
@Table(name = "reservation")
public class Reservation {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    private String nomClient;
    private int nombrePlaces;
 
    // Relation Many-to-One avec Seance
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "seance_id")
    private Seance seance;
 
    // ─── Constructeurs ───────────────────────────────
    public Reservation() {}
 
    public Reservation(String nomClient, int nombrePlaces, Seance seance) {
        this.nomClient = nomClient;
        this.nombrePlaces = nombrePlaces;
        this.seance = seance;
    }
 
    // ─── Getters & Setters ───────────────────────────
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
 
    public String getNomClient() { return nomClient; }
    public void setNomClient(String nomClient) { this.nomClient = nomClient; }
 
    public int getNombrePlaces() { return nombrePlaces; }
    public void setNombrePlaces(int nombrePlaces) { this.nombrePlaces = nombrePlaces; }
 
    public Seance getSeance() { return seance; }
    public void setSeance(Seance seance) { this.seance = seance; }
}