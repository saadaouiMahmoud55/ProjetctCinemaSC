package com.example.demo.dsi21.model;
 
import jakarta.persistence.*;
 
@Entity
@Table(name = "salle")
public class Salle {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    private String nom;
    private int capacite;
 
    // ─── Constructeurs ───────────────────────────────
    public Salle() {}
 
    public Salle(String nom, int capacite) {
        this.nom = nom;
        this.capacite = capacite;
    }
 
    // ─── Getters & Setters ───────────────────────────
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
 
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
 
    public int getCapacite() { return capacite; }
    public void setCapacite(int capacite) { this.capacite = capacite; }
}
 