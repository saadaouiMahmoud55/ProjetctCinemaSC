package com.example.demo.dsi21.controller;
 
import com.example.demo.dsi21.model.Salle;
import com.example.demo.dsi21.service.SalleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
 
import java.util.List;
 
@RestController
@RequestMapping("/api/salles")
@CrossOrigin(origins = "*")
public class SalleController {
 
    @Autowired
    private SalleService salleService;
 
    // ── GET toutes les salles ───────────────────────
    @GetMapping
    public List<Salle> getAllSalles() {
        return salleService.findAll();
    }
 
    // ── GET salle par ID ────────────────────────────
    @GetMapping("/{id}")
    public ResponseEntity<Salle> getSalleById(@PathVariable Long id) {
        return salleService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
 
    // ── POST créer salle ────────────────────────────
    @PostMapping
    public Salle createSalle(@RequestBody Salle salle) {
        return salleService.save(salle);
    }
 
    // ── PUT modifier salle ──────────────────────────
    @PutMapping("/{id}")
    public ResponseEntity<Salle> updateSalle(@PathVariable Long id,
                                              @RequestBody Salle details) {
        return salleService.findById(id).map(s -> {
            s.setNom(details.getNom());
            s.setCapacite(details.getCapacite());
            return ResponseEntity.ok(salleService.save(s));
        }).orElse(ResponseEntity.notFound().build());
    }
 
    // ── DELETE supprimer salle ──────────────────────
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSalle(@PathVariable Long id) {
        if (salleService.findById(id).isEmpty())
            return ResponseEntity.notFound().build();
        salleService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
 
    // ── GET nombre de salles ────────────────────────
    @GetMapping("/count")
    public long countSalles() {
        return salleService.count();
    }
}